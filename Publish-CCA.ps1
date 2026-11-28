$ErrorActionPreference = 'Stop'
Set-Location $PSScriptRoot
function Check { if ($LASTEXITCODE -ne 0) { throw "Command failed: $LASTEXITCODE" } }
if (-not (Get-Command gh -ErrorAction SilentlyContinue)) { throw 'Install GitHub CLI first: winget install --id GitHub.cli' }
if (-not (Get-Command git -ErrorAction SilentlyContinue)) { throw 'Install Git first.' }
gh auth status; Check
$owner = gh api user --jq '.login'; Check
$repo = "$owner/CCA"
if (Test-Path .git) { throw 'Use a freshly extracted project folder.' }
gh repo view $repo --json name 2>$null | Out-Null
if ($LASTEXITCODE -eq 0) { throw "Repository $repo already exists; no files overwritten." }
git init -b main; Check
git add .; Check
git commit -m 'Initial CCA Android prototype'; Check
gh repo create $repo --public --source=. --remote=origin --push; Check
Start-Process "https://github.com/$repo/actions"
Write-Host "Repository: https://github.com/$repo"

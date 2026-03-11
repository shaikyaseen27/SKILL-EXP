# SKILL-1: Git Version Control

## Introduction
Git Version Control is used to manage and track changes in project files. It helps developers collaborate by saving different versions of code safely.

## Project Structure
```
skill1-git-demo/
├── src/main/java/com/gitdemo/
│   ├── Main.java
│   └── Notes.txt
├── pom.xml
├── .gitignore
└── README.md
```

## Git Workflow Steps

### STEP 1: Initialize Git
```bash
mkdir skill1-git-demo
cd skill1-git-demo
git init
git config --global user.name "Your Name"
git config --global user.email "your@email.com"
git config --list
```

### STEP 2: Create Files & Stage
```bash
# Files are already in the project
git status          # Files appear in red (untracked)
git add .
git status          # Files appear in green (staged)
```

### STEP 3: Commit
```bash
git commit -m "Initial commit: Add Main.java and Notes.txt"
```

### STEP 4: Push to GitHub
```bash
# Create repo 'git-skill1' on GitHub (public, no README)
git remote add origin https://github.com/your-username/git-skill1.git
git branch -M main
git push -u origin main
```

### STEP 5: Create feature-update branch
```bash
git checkout -b feature-update
# Make changes to Main.java
git add .
git commit -m "feature: added greeting method"
```

### STEP 6: Create bug-fix branch
```bash
git checkout main
git checkout -b bug-fix
# Fix a bug
git add .
git commit -m "fix: corrected output message"
```

### STEP 7: Merge both branches into main
```bash
git checkout main
git merge feature-update
git merge bug-fix
```

### STEP 8: Resolve merge conflicts (if any)
```bash
# Open conflicted file, remove conflict markers (<<<<, ====, >>>>)
# Keep the correct code
git add .
git commit -m "resolve: merge conflict in Main.java"
git log --oneline --graph
```

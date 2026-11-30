# Assessment 2 â€“ Git Scenario-Based Assessment

Command-based solutions (`.txt`) for all **20 scenario-based Git exercises** from [Assignment_2_ Git_Scenario_Based_Assessment.docx](../Docs/Assignment_2_%20Git_Scenario_Based_Assessment.docx).

- **Target Environment**: Git 2.28+, Bash-style CLI
- **Defaults**: `main` as the default branch, `origin` as the remote (unless noted otherwise)
- **Total Questions**: 20 (Part 1: Q1â€“Q10 Git Fundamentals, Part 2: Q11â€“Q20 Branching & Merging)

---

## Question Index

### Part 1 â€“ Git Fundamentals (Q1 â€“ Q10)

| Q | Title | Level | Topics Covered | Solution |
|---|---|---|---|---|
| Q1 | Starting Version Control for a Billing Project | Easy | Repository init with `main`, checking untracked status | [assignment_1.txt](./assignment_1.txt) |
| Q2 | Configuring Identity and Making the First Commit | Easy | `git config --global`, staging, initial commit | [assignment_2.txt](./assignment_2.txt) |
| Q3 | Committing Only the Finished Work | Easy | Selective staging, commit message, status validation | [assignment_3.txt](./assignment_3.txt) |
| Q4 | Joining a Team by Cloning the Repository | Easy | `git clone` with custom directory name, `git log --oneline` | [assignment_4.txt](./assignment_4.txt) |
| Q5 | Publishing a Local Project to GitHub | Medium | `git remote add`, upstream push (`-u origin main`), verify | [assignment_5.txt](./assignment_5.txt) |
| Q6 | Push Rejected: Syncing with Teammates | Medium | `git fetch`, log divergence inspection, `git merge`, push | [assignment_6.txt](./assignment_6.txt) |
| Q7 | Keeping Passwords and Build Files Out of Git | Medium | `.gitignore` rules, negation pattern (`!audit.log`), stage & commit | [assignment_7.txt](./assignment_7.txt) |
| Q8 | A Password Was Already Committed | Medium | `git rm --cached`, commit, security explanation & credential rotation | [assignment_8.txt](./assignment_8.txt) |
| Q9 | Moving from HTTPS to SSH | Hard | `ssh-keygen`, ssh-agent setup, GitHub test, `git remote set-url` | [assignment_9.txt](./assignment_9.txt) |
| Q10 | Fixing the Last Commit Before Pushing | Hard | `git commit --amend`, amending staged files, shared branch explanation | [assignment_10.txt](./assignment_10.txt) |

---

### Part 2 â€“ Branching and Merging (Q11 â€“ Q20)

| Q | Title | Level | Topics Covered | Solution |
|---|---|---|---|---|
| Q11 | Building a Feature Without Touching `main` | Easy | `git switch -c`, verify current branch, branch listing | [assignment_11.txt](./assignment_11.txt) |
| Q12 | Renaming and Cleaning Up Branches | Easy | Branch rename (`-m`), safe local delete (`-d`), remote delete | [assignment_12.txt](./assignment_12.txt) |
| Q13 | Merging a Finished Feature in a Straight Line | Medium | Fast-forward only merge (`--ff-only`), linear graph display | [assignment_13.txt](./assignment_13.txt) |
| Q14 | Merging Parallel Work with a Merge Commit | Medium | Explicit merge commit (`--no-ff`), custom merge message, graph | [assignment_14.txt](./assignment_14.txt) |
| Q15 | Resolving a Merge Conflict in the Website Title | Medium | Conflict identification, conflict resolution, completing merge | [assignment_15.txt](./assignment_15.txt) |
| Q16 | Cancelling a Risky Merge | Medium | List unmerged files, aborting merge (`git merge --abort`), verify | [assignment_16.txt](./assignment_16.txt) |
| Q17 | Rebasing a Feature onto the Latest `main` | Hard | Rebase linear history, fast-forward integration into `main` | [assignment_17.txt](./assignment_17.txt) |
| Q18 | Conflict in the Middle of a Rebase | Hard | Rebase conflict resolution, continue rebase, rebase abort option | [assignment_18.txt](./assignment_18.txt) |
| Q19 | Merge or Rebase on a Shared Branch? | Hard | Collaboration decision & rationale, shared branch merge workflow | [assignment_19.txt](./assignment_19.txt) |
| Q20 | Release Week: Feature Branch to Production | Hard | End-to-end lifecycle: feature branch, sync with remote, conflict resolution, release merge, cleanup | [assignment_20.txt](./assignment_20.txt) |

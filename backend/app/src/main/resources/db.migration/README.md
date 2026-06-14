## Flyway Migration Structure

```
V{date}.{sequence-number}__{description}.sql
```

**Rules:**  
date = YYYYMMDD  
description = Description of the migration with capital letters and underscores as spaces  
sequence-number = A number to differentiate between migrations on the same date (ex: 01, 02, 03, ...)  

__Example:__  
```
V20251201.1__CREATE_NEW_TABLE.sql
```
1.  The Power of the Interface
    - I did not have to change anything in App.java or in my service classes when I switched from InMemoryListRepository to InMemoryMapRepository. 
    - This worked because both use the same IRepository interface, so the app doesn't care if it's a list or a hashmap. I just swapped the implementation in the wiring/main file using dependency injection.

2.  Algorithmic Experience ($O(n)$ vs. $O(1)$)
    - The ArrayList was slower because it searched one by one O(n), while the HashMap was much faster since it uses keys O(1).
    - The repository pattern lets us improve performance without changing the rest of the app.

3. Production Stability vs Development Speed
    - RAM-based repositories are fast but temporary, so they lose data when the app stops. 
    - Persistence is important. Docker helps keep the database consistent across environments.

4. The Manual IoC Experience
    - Putting all the new keywords in Main.java made the setup clearer and easier to manage. 
    - The spring boot is doing this automatically when it uses @Service and @Repository by wiring everything together. 

5. Single Responsibility & Reusability
    - Moving logic out of App.java made the code cleaner since now it only handles input/output.
    - Most of the service and repository code could be reused in a mobile app, since the logic is separate from the UI.
    - The service layer acts like the "brain" of the app and can be reused across different platforms. 
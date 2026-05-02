# Járműadat-kezelő Desktop Alkalmazás (JavaFX) 

Rétegelt architektúrájú asztali szoftver járműadatok validálására és perzisztens tárolására.

## Alkalmazott technológiák
*   **Nyelv:** Java
*   **GUI:** JavaFX
*   **Adatbázis:** SQLite
*   **Build eszköz:** Maven

## Építőkövek és minták
A projekt fókuszában az adathozzáférési réteg (Data Access Layer) professzionális kialakítása állt:
*   **DAO (Data Access Object) minta:** Interfész alapú megközelítés (`JarmuDAO`), amely elválasztja az üzleti logikát az SQLite adatbázis-műveletektől.
*   **Singleton minta:** Az adatbázis-kapcsolat hatékony kezelése érdekében.
*   **MVC (Model-View-Controller) architektúra:** A logikai felépítés következetes szétválasztása a felhasználói felülettől.

## Funkciók
*   **Járművek listázása:** Az összes tárolt jármű lekérdezése az adatbázisból (`findAll`).
*   **Új jármű rögzítése:** Új rekordok hozzáadása validált adatokkal (`add`).
*   **SQLite integráció:** Perzisztens adattárolás helyi adatbázis fájlban.
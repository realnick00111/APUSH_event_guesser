import java.util.LinkedList;
import java.util.List;

public class event {
    public int start;
    public int end;
    public String name;

    public event(int _timeStart, int _timeEnd, String _name) {
        start = _timeStart;
        end = _timeEnd;
        name = _name;
    }

    public event(int _time, String _name) {
        start = _time;
        end = _time;
        name = _name;
    }

    public static List<event> loadEvents() {
        List<event> events = new LinkedList<event>();

        // Early Colonization
        /*
        events.add(new event(1492, "Columbus arrives; Columbian Exchange begins; Spain sends conquistadors; encomienda system"));
        events.add(new event(1587, "Roanoke Colony (Sir Walter Raleigh); disappears by 1590"));
        events.add(new event(1588, "England defeats Spanish Armada; becomes dominant naval power"));
        events.add(new event(1607, "Jamestown founded; Virginia Company; John Smith; martial law"));
        events.add(new event(1609, 1610, "Starving Time; Powhatan aid; tobacco saves colony; indentured servants; headright system (1618)"));
        events.add(new event(1619, "House of Burgesses; representative government; slavery begins"));
        events.add(new event(1620, "Plymouth founded; Mayflower Compact; self-government; aid from Native Americans"));
        events.add(new event(1629, 1642, "Great Puritan Migration"));
        events.add(new event(1635, "Connecticut colony charter"));
        events.add(new event(1649, "Maryland Act of Toleration"));
        events.add(new event(1650, 1750, "Salutary Neglect"));
        events.add(new event(1670, "Bacon's Rebellion; leads to Black Codes"));
        events.add(new event(1692, "Salem Witch Trials"));
        events.add(new event(1730, 1740, "Great Awakening; Jonathan Edwards; George Whitefield"));
        events.add(new event(1700, "Enlightenment ideas; Ben Franklin")); */
    
        // Road to Independence
        events.add(new event(1754, "Albany Plan of Union"));
        events.add(new event(1754, 1763, "French and Indian War"));
        events.add(new event(1763, "Proclamation of 1763; end of salutary neglect"));
        events.add(new event(1764, "Sugar Act; Currency Act"));
        events.add(new event(1765, "Stamp Act; 'No taxation without representation'"));
        events.add(new event(1766, "Stamp Act repealed; Declaratory Act"));
        events.add(new event(1767, "Townshend Acts; writs of assistance"));
        events.add(new event(1770, "Boston Massacre"));
        events.add(new event(1773, "Boston Tea Party"));
        events.add(new event(1774, "Intolerable Acts; First Continental Congress"));
        events.add(new event(1775, "Lexington & Concord; Second Continental Congress; Washington leads army; Olive Branch Petition"));
        events.add(new event(1776, "Common Sense; Declaration of Independence"));
        events.add(new event(1777, "Articles of Confederation"));
        events.add(new event(1778, "Franco-American Alliance"));
        events.add(new event(1783, "Treaty of Paris"));
    
        // Early Republic
        events.add(new event(1787, "Constitutional Convention; Great Compromise; 3/5 Compromise"));
        events.add(new event(1789, "Constitution ratified; Washington elected"));
        events.add(new event(1791, "Bill of Rights"));
        events.add(new event(1797, "Adams presidency; XYZ Affair; Alien & Sedition Acts"));
        events.add(new event(1801, "Jefferson elected; Marbury v. Madison"));
        events.add(new event(1803, "Louisiana Purchase; Lewis & Clark"));
        events.add(new event(1807, "Embargo Act"));
        events.add(new event(1812, "War of 1812"));
        events.add(new event(1819, "Panic of 1819"));
        events.add(new event(1820, "Missouri Compromise"));
        events.add(new event(1824, "Corrupt Bargain"));
        events.add(new event(1829, "Jackson presidency; Era of Common Man"));
        events.add(new event(1830, "Indian Removal Act; Trail of Tears"));
        events.add(new event(1832, "Nullification Crisis"));
        events.add(new event(1837, "Panic of 1837"));
    
        // Pre-Civil War & Civil War
        events.add(new event(1845, "Texas annexed; Polk elected"));
        events.add(new event(1846, "Oregon Treaty; Mexican-American War"));
        events.add(new event(1848, "Treaty of Guadalupe Hidalgo"));
        events.add(new event(1850, "Compromise of 1850"));
        events.add(new event(1852, "Uncle Tom's Cabin published"));
        events.add(new event(1854, "Kansas-Nebraska Act; Republican Party forms"));
        events.add(new event(1855, "Bleeding Kansas"));
        events.add(new event(1857, "Dred Scott decision"));
        events.add(new event(1858, "Lincoln-Douglas debates"));
        events.add(new event(1859, "John Brown's Raid"));
        events.add(new event(1860, "Southern secession; Confederacy formed"));
        events.add(new event(1861, "Civil War begins (Fort Sumter)"));
        events.add(new event(1863, "Emancipation Proclamation"));
        events.add(new event(1865, "Civil War ends; Lincoln assassinated; Reconstruction begins"));
        events.add(new event(1867, "Military Reconstruction Act"));
        events.add(new event(1869, "15th Amendment"));
        events.add(new event(1873, "Panic of 1873"));
        events.add(new event(1877, "Compromise of 1877"));
    
        // Gilded Age & Progressive Era
        events.add(new event(1890, "McKinley Tariff; Sherman Anti-Trust Act"));
        events.add(new event(1898, 1900, "Spanish-American War"));
        events.add(new event(1901, "Platt Amendment"));
        events.add(new event(1904, "Panama Canal; Roosevelt Corollary"));
        events.add(new event(1912, "Wilson elected"));
        events.add(new event(1914, "WWI begins; US neutrality"));
        events.add(new event(1915, "Lusitania sunk"));
        events.add(new event(1917, "Zimmerman Telegram; US enters WWI; Espionage Act"));
        events.add(new event(1918, "Sedition Act; 14 Points"));
    
        // 1920s & Great Depression
        events.add(new event(1929, "Stock Market Crash; Great Depression begins"));
        events.add(new event(1932, "FDR elected; New Deal begins"));
        events.add(new event(1933, "Banking Act; FDIC; AAA; PWA; SEC"));
        events.add(new event(1934, "Second New Deal; WPA; Social Security"));
        events.add(new event(1935, "Neutrality Act"));
        events.add(new event(1937, "Neutrality Act"));
        events.add(new event(1940, "Selective Service Act"));
        events.add(new event(1941, "Lend-Lease Act; Atlantic Charter; Pearl Harbor"));
    
        // WWII & Cold War
        events.add(new event(1944, "D-Day"));
        events.add(new event(1945, "Yalta Conference; Potsdam Conference; Hiroshima & Nagasaki; WWII ends"));
        events.add(new event(1947, "Truman Doctrine; Marshall Plan"));
        events.add(new event(1949, "NATO"));
        events.add(new event(1950, 1953, "Korean War; McCarthyism"));
        events.add(new event(1954, "Brown v. Board of Education"));
        events.add(new event(1957, "Sputnik; NASA created"));
        events.add(new event(1961, "JFK elected; Bay of Pigs; Vietnam begins"));
        events.add(new event(1962, "Cuban Missile Crisis"));
        events.add(new event(1963, "JFK assassinated; LBJ becomes president"));
        events.add(new event(1964, "Civil Rights Act"));
        events.add(new event(1965, "Great Society"));
        events.add(new event(1969, "Moon Landing; Nixon presidency"));
        events.add(new event(1972, 1974, "Watergate Scandal"));
        events.add(new event(1974, "Nixon resigns"));
        events.add(new event(1979, "Three Mile Island"));
    
        // Modern Era
        events.add(new event(1981, "Reagan elected; first space shuttle"));
        events.add(new event(1983, "Strategic Defense Initiative"));
        events.add(new event(1986, "Iran-Contra Affair"));
        events.add(new event(1989, "George H.W. Bush elected"));
        events.add(new event(1991, "Gulf War; Operation Desert Storm"));
        events.add(new event(1993, "Clinton elected"));
        events.add(new event(1994, "NAFTA"));
        events.add(new event(2000, "George W. Bush elected"));
        events.add(new event(2001, "September 11 attacks; Patriot Act"));

        return events;
    }

}

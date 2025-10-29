# MeetingPlanner Unit Test Tailan

##  1. Tailbar
Ene tosol n MeetingPlanner sistemiig heregjuuleh tuunig JUNIT4 ashiglan unit test tuvshind shalgasan bolno
System n uulzalt tovloh, tsagiin davhtsal shalgah, hun bolon oroonii choloot baigaag shalgah zereg 4 bolomjiig hangadag.

---

## 2. Hiisen testuud
| Class | Testiin too | Tailbar|
|--------|-------------|-------------|
| Calendar | 4 | Uulzalt nemeh, davhtsal shalgah, buruu ognoog shalgah |
| Meeting | 2 | obiekt uusgeh bas nemeh shalgah |
| Room | 2 | Orooniii davhardaliig shalgah|
| Person | 2 | hhunii zawgui esehiig shalgah |
| Organization | 2 | Ajiltan ba oroo haih |

**Total:** 12 unit tests hiigdsen.

---

## 3. Ilersen bolon zasssan aldaanuud 
| Aldaa | Tailbar | Herhen zassan be|
|--------|--------------|-----|
| NullPointerException | description talbar `null` uyd aldaa garsan |  `Calendar.addMeeting()` dotor null shalgalt nemsen.|
| Huchingui ognoo | “13 dah sar” bolon “35 nii odor” geh met utguud zovshoorogdoj bsn | Ognoo shalgah nohtsol nemsen |
| Uulzalt davhtsalt | Neg tsagt 2 uulzalt burtgegdej boldog bsn |  `TimeConflictException` ashiglan davhardliig arilgasan |

---

## 4. Ashiglasan heregseluud
- Java 17  
- JUnit 4.13.2  
- Hamcrest 1.3  
- Visual Studio Code  
- Manual build and run (`javac`, `java` commands)

---

## 5. Ur dun 
Buh test amjilttai bolson.  

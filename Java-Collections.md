# Tasca S1.03 - Java Collections
## Descripció

En aquesta tasca treballarem els conceptes fonamentals de les col·leccions en Java, tot posant especial atenció a les classes més comunes de la llibreria `java.util`, com ara `ArrayList`, `HashSet`, `HashMap` i `ListIterator`.

L’objectiu és reforçar la teva comprensió sobre com es creen, modifiquen i recorren aquestes estructures de dades, així com veure el seu comportament davant situacions com la gestió de duplicats, la comparació d’objectes o la manipulació de l’ordre d’elements. També posaràs en pràctica la lectura i escriptura de fitxers, així com la interacció amb l’usuari.

Tot plegat et permetrà desenvolupar petits programes que combinen diverses col·leccions de manera pràctica, clara i ben estructurada.

**Recomanacions generals**

- Utilitza IntelliJ per a tots els exercicis.
- Segueix les bones pràctiques indicades a l’Sprint 0 per garantir la qualitat del codi i de les entregues.
- Pots fer servir projectes Java senzills, Maven o Gradle.
- Escriu el codi en anglès.

---

> ⚠️ A més de practicar amb col·leccions, aquesta tasca és una oportunitat per **millorar l'organització del teu codi**. Et recomanem que:
>
> - **Separis responsabilitats** en mètodes i, si és necessari, en classes diferents.
> - Evitis escriure tota la lògica dins del `main`.
> - Escriguis **codi reutilitzable, llegible i fàcil de provar**.
> - A part de en la implementació, pensis en el disseny de la solució.
>
> Aquest enfocament t’ajudarà a desenvolupar projectes més robustos i mantenibles en el futur.


---

## ⭐ Nivell 1
### 🧩 Exercici 1 — Duplicats

En aquest exercici faràs servir dues de les col·leccions més habituals de Java: `ArrayList` i `HashSet`. Practicaràs com afegir i modificar elements, i observaràs com es comporten aquestes col·leccions davant la presència de duplicats.

**Enunciat**  
Crea una classe anomenada `Month` amb un atribut `name`, que emmagatzemi el nom del mes. Afegeix 11 objectes `Month` a un `ArrayList`, deixant fora "Agost". Insereix aquest mes a la posició corresponent i comprova que l’ordre dels mesos és correcte.

Converteix després l’`ArrayList` en un `HashSet` i verifica que no es permeten duplicats.

Finalment, recorre la col·lecció amb un bucle `for` i amb un `Iterator`.

---

### 🧩 Exercici 2 — ListIterator

Aquest exercici et permet practicar la manipulació de llistes i l’ús de `ListIterator`.

**Enunciat**

- Crea i emplena una `List<Integer>`.
- Crea una segona llista i insereix-hi els mateixos elements però en ordre invers.
- Utilitza un `ListIterator` per llegir els elements de la primera i afegir-los a la segona.


---

### 🧩 Exercici 3 — Capital Game

En aquest exercici posarem en pràctica la lectura de fitxers, l’ús de col·leccions com `HashMap` i la interacció amb l’usuari mitjançant un petit joc de preguntes.

A partir del fitxer [`countries.txt`](./resources/countries.txt) (consulta l’apartat de recursos), que conté parelles de país i capital separades per comes, el programa ha de llegir totes les dades i emmagatzemar-les en un `HashMap<String, String>`, on la clau és el nom del país i el valor, la seva capital.

Un cop carregades les dades, el programa demanarà el nom de l’usuari/ària i començarà el joc. 

El funcionament consisteix a realitzar 10 preguntes, escollint aleatòriament 10 països diferents del `HashMap`. 

En cada ronda, es mostrarà el nom d’un país i la persona usuària haurà d’introduir el nom de la seva capital. Si la resposta és correcta (tenint en compte majúscules i minúscules), es sumarà un punt a la seva puntuació. 

Al final de les 10 preguntes, es mostrarà la puntuació total obtinguda i el programa guardarà el nom de la persona i la seva puntuació en un fitxer anomenat `classificacio.txt`.

**⚙️ Organitza el programa:**

No posis tota la lògica dins del main. Deixa que el main només coordini el funcionament general i reparteix les responsabilitats en diverses classes separades.
Per exemple: una classe per llegir el fitxer, una altra per la lògica del joc i una altra per desar la classificació.

Si vols anar una mica més enllà, pots encapsular part de la lògica en classes de negoci, com ara Player (per guardar el nom i la puntuació) o Question (per representar cada pregunta i resposta).

Això t’ajudarà a tenir un codi més clar, modular i fàcil de mantenir i provar.

---
## ⭐⭐ Nivell 2

En aquest nivell treballarem amb col·leccions com `HashSet` i amb ordenació d’objectes mitjançant `Comparable` i `Comparator`. L'objectiu és entendre com Java compara i organitza objectes a partir de certes regles que nosaltres definim. També aprofundirem en la importància de sobreescriure mètodes com `equals()` i `hashCode()` per controlar els duplicats, així com en la manera d'ordenar objectes personalitzats.

### 🧩 Exercici 1 — HashSet sense duplicats exactes

Crea una classe anomenada `Restaurant` amb dos atributs: `nom (String)` i `puntuació (int)`. Implementa els mètodes necessaris (`equals()` i `hashCode()`) perquè **no es puguin introduir objectes `Restaurant` amb el mateix nom i la mateixa puntuació** dins un `HashSet`.

> ℹ️ **Important:**  
> Pot haver-hi restaurants amb el mateix nom si la puntuació és diferent, però **no pot haver-hi duplicats exactes** (mateix nom i mateixa puntuació).


### 🧩 Exercici 2 — Ordenació múltiple

A partir de la classe `Restaurant` del programa anterior, implementa la funcionalitat necessària perquè els objectes es **puguin ordenar alfabèticament pel nom** i, en cas que coincideixin, **per puntuació en ordre descendent**.

> ℹ️ Pots fer-ho implementant la interfície `Comparable` o mitjançant un `Comparator`, segons consideris més adient.

 **Exemple d'ordre:**
```
nom: Restaurant A, puntuació: 9  
nom: Restaurant A, puntuació: 7  
nom: Restaurant B, puntuació: 8  
```

---
## ⭐⭐⭐ Nivell 3 

En aquest nivell implementarem una petita aplicació per gestionar i mostrar persones llegides des d’un fitxer. Practicarem la **lectura de fitxers CSV**, la **creació de menús interactius** i l’**ordenació dinàmica d’objectes** segons diferents criteris (nom, cognom i DNI). L’objectiu és entendre com estructurar una aplicació modular que permeti llegir, mostrar i ordenar dades d’una manera flexible.

### 🧩 Exercici 1 — Gestor de persones amb ordenació

Crea una aplicació capaç de llegir un fitxer CSV. Aquest fitxer té 3 camps: nom, cognom i DNI, per cada registre. Es tracta d’ordenar les persones llegides del fitxer, mitjançant el seu nom, cognom o DNI. Pots fer servir la llista que creguis més adient.  

La classe Persona té 3 atributs:  
```
nom  
cognom  
DNI  
```

La classe principal té el següent menú:

1.  Introduir persona.  
2. Mostrar les persones ordenades per nom (A-Z).  
3. Mostrar les persones ordenades per nom (Z-A).  
4. Mostrar les persones ordenades per cognoms (A-Z).  
5. Mostrar les persones ordenades per cognoms (Z-A).  
6. Mostrar les persones ordenades per DNI (1-9).  
7. Mostrar les persones ordenades per DNI (9-1).  
0. Sortir.

El programa haurà de llistar les persones com el següent exemple:

```bash
___Nom___ ____Cognoms___ __NIF__  
Andreu          Ballestero Llenas    34835767J  
Miquel          Bayona Font          48743957B  
Guillem         Capdevila Riu        33957834J  
Albert          Carbonell Ferrer     77364986R  
Ferran          Casas Coderch        23047848P  
Maria           Casellas Fuste       47102244S  
Genis           Ciutat Vendrell      39718459N
```
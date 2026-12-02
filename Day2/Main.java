import java.util.LinkedHashMap;
import java.util.Map;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        var input = "vgovogorroggbbgoobovbrgbvggrbvoggbvorbvbvovvovorogbrvrvrogggogoggvggrgrrbgogbborbbgbbrbrorgvgrvgbggrrbrrvvggovogvgrborbobrbogovroogvggrgrorbrovrogroggbvgggbgoorrrbrvogvbvvoooogrvvvbbvggoroggrvbogrrvorvbrbovbgvborogrgrbgbggrrrrvvrrbgorgborbvgrvrrogrggrrggrbbbbvovrorrrrvbvorgrvogbvgoorbvggggrogobvbgvgvoogrgvoggbbvogogbrgggvbvovvvbvrogorvbrbrrrrvovggrrvogoggrovvgggggbrbbbvbvgbogobbvrgvobvbgvbbvvgorvgrgogoobgvrvbvggorrrogrrbgbvgooggggoogogbgrrvoorrvgvbrgorgggbgvgovrrvrbgvgrrrvgogrvrgobggvbrgbgrvoggggovogorovvvorrgrorvorbvvrrgbbrgbrggbvggbbrorggboggvrobvbrgoorgvgrrbrovgrgbrgrobbgvvgbbooogovogvgovrbrogvrrvoborggvrvrvvrrgvvggvgbvogggrvgoogvrgrvrroggbrgvgbgorbgorrgbbvgbbbgovrvvgorrbvgvbvovvoovvgvgggbooovrvrrrgogbbogbgogrbrbbgrvbbrbvbgvrbgobgrobgggggorgggrrgoggrgrgvrrbgbobggbvrbrbggrogrborvvvbrbbrogrrggrovgrgvovgvorrrogobgogrvogvrgrgvovrgvgrrrrgobgvrvrbbgrgoorgrgbggrrobbgborbogbbvrvobgbbggbggogorrgoovoggobgggvvovbrogggvbgogobobgvbgbgogrvvbrgvrgrgbovbogrobogbogoogorbrgbrrbrrgroogggrbbggrbbggvborgroogrvrgvovvvooobbggrogvobogvgobooogoooggrogooggvvborogrgbbooorgvgovb";
    
        Map<Character, Integer> distances = new HashMap<>();

        distances.put('r', 1);
        distances.put('o', 2);
        distances.put('y', 3);
        distances.put('g', 4);
        distances.put('b', 5);
        distances.put('v', 6);  

        Map<Character, Integer> newOrder = new LinkedHashMap<>();

        newOrder.put('r', 0);
        newOrder.put('v', 0);
        newOrder.put('b', 0);
        newOrder.put('g', 0);
        newOrder.put('y', 0);
        newOrder.put('o', 0);

        for (char c : input.toCharArray()) {
            newOrder.put(c, newOrder.get(c) + 1);
        }

        // groovyyoyo
        // rvgyyyoooo

        // roygbvroygbvroygbv
        // rrrvvvbbbgggyyyooo

        StringBuilder newInput = new StringBuilder();

        for (Map.Entry<Character, Integer> entry : newOrder.entrySet()) {
            for (int i=0; i< entry.getValue(); i++ ) {
                newInput.append(entry.getKey());
            }
        }

        input = newInput.toString();

        var first = 1;
        var second = 0;

        var distanceTravelled = 0;
        for (char c : input.toCharArray()) {
            second = distances.get(c);

            if (first < second) {
                distanceTravelled += second - first;
            }
            else if (first == second) {
                distanceTravelled += 6;
            }
            else {
                distanceTravelled += second - first + 6;
            }

            first = second;
        }

        System.out.println(distanceTravelled);
    }
}
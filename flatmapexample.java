import reactor.core.publisher.Flux;

public class FlatMapExample {
    public static void main(String[] args) {
        System.out.println("---- flatMap() Operator Example ----");

        Flux<String> letters = Flux.just("A", "B", "C");
        letters.flatMap(letter -> Flux.just(letter, letter.toLowerCase()))
               .subscribe(System.out::println);
    }
}



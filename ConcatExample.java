import reactor.core.publisher.Flux;

public class ConcatExample {
    public static void main(String[] args) {
        System.out.println("---- concat() Operator Example ----");

        Flux<String> flux1 = Flux.just("A", "B", "C");
        Flux<String> flux2 = Flux.just("D", "E", "F");
        Flux.concat(flux1, flux2)
            .subscribe(System.out::println);
    }
}




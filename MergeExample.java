import reactor.core.publisher.Flux;

public class MergeExample {
    public static void main(String[] args) {
        System.out.println("---- merge() Operator Example ----");

        Flux<String> flux1 = Flux.just("A", "B", "C");
        Flux<String> flux2 = Flux.just("X", "Y", "Z");
        Flux.merge(flux1, flux2)
            .subscribe(System.out::println);
    }
}




import reactor.core.publisher.Flux;

public class FilterExample {
    public static void main(String[] args) {
        System.out.println("---- filter() Operator Example ----");

        Flux<Integer> numbers = Flux.just(1, 2, 3, 4, 5, 6);
        numbers.filter(n -> n % 2 == 0)
               .subscribe(System.out::println);
    }
}


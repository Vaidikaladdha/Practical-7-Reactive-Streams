import reactor.core.publisher.Flux;

public class ReduceExample {
    public static void main(String[] args) {
        System.out.println("---- reduce() Operator Example ----");

        Flux<Integer> numbers = Flux.just(1, 2, 3, 4, 5);
        numbers.reduce((a, b) -> a + b)
               .subscribe(sum -> System.out.println("Sum = " + sum));
    }
}




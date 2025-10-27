import reactor.core.publisher.Flux;

public class ZipExample {
    public static void main(String[] args) {
        System.out.println("---- zip() Operator Example ----");

        Flux<String> names = Flux.just("Alice", "Bob", "Charlie");
        Flux<Integer> ages = Flux.just(24, 30, 28);
        Flux.zip(names, ages, (name, age) -> name + " is " + age + " years old")
            .subscribe(System.out::println);
    }
}

 




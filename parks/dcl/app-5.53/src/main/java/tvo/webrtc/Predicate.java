package tvo.webrtc;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public interface Predicate<T> {
    boolean test(T t);

    default Predicate<T> or(final Predicate<? super T> predicate) {
        return new Predicate<T>() { // from class: tvo.webrtc.Predicate.1
            @Override // tvo.webrtc.Predicate
            public boolean test(T t) {
                return Predicate.this.test(t) || predicate.test(t);
            }
        };
    }

    default Predicate<T> and(final Predicate<? super T> predicate) {
        return new Predicate<T>() { // from class: tvo.webrtc.Predicate.2
            @Override // tvo.webrtc.Predicate
            public boolean test(T t) {
                return Predicate.this.test(t) && predicate.test(t);
            }
        };
    }

    default Predicate<T> negate() {
        return new Predicate<T>() { // from class: tvo.webrtc.Predicate.3
            @Override // tvo.webrtc.Predicate
            public boolean test(T t) {
                return !Predicate.this.test(t);
            }
        };
    }
}

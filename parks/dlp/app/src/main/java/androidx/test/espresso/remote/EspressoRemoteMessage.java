package androidx.test.espresso.remote;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public interface EspressoRemoteMessage {

    public interface From<T, M> {
        T fromProto(M m);
    }

    public interface To<M> {
        M toProto();
    }
}

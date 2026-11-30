package nb0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public @interface d {

    public enum a {
        DEFAULT,
        SIGNED,
        FIXED
    }

    a intEncoding() default a.DEFAULT;

    int tag();
}

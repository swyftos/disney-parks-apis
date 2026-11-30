package oc0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public @interface d {

    public enum a {
        DEFAULT,
        SIGNED,
        FIXED
    }

    a intEncoding() default a.DEFAULT;

    int tag();
}

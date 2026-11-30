package wg;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class b extends RuntimeException {
    private static final long serialVersionUID = -7530898992688511851L;

    b(Throwable th2) {
        super("Unexpected exception thrown by non-Glide code", th2);
    }
}

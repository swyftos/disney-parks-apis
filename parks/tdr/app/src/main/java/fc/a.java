package fc;

/* JADX INFO: compiled from: RxJavaErrorHandler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public abstract class a {
    public final String b(Object obj) {
        try {
            return c(obj);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return obj.getClass().getName() + ".errorRendering";
        } catch (Throwable th) {
            Wb.a.d(th);
            return obj.getClass().getName() + ".errorRendering";
        }
    }

    protected String c(Object obj) throws InterruptedException {
        return null;
    }

    public void a(Throwable th) {
    }
}

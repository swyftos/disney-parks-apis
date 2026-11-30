package um0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class b {
    public static RuntimeException a(Throwable th) {
        throw cn0.a.a(th);
    }

    public static void b(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }
}

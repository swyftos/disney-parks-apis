package io.realm.internal;

import android.content.Context;
import io.realm.M;
import io.realm.U;
import io.realm.exceptions.RealmException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: ObjectServerFacade.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class i {
    private static final i a = new i();
    private static i b;

    /* JADX INFO: compiled from: ObjectServerFacade.java */
    public interface a {
    }

    /* JADX INFO: compiled from: ObjectServerFacade.java */
    public interface b {
    }

    static {
        b = null;
        try {
            b = (i) Class.forName("io.realm.internal.SyncObjectServerFacade").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (ClassNotFoundException unused) {
        } catch (IllegalAccessException e) {
            throw new RealmException("Failed to init SyncObjectServerFacade", e);
        } catch (InstantiationException e2) {
            throw new RealmException("Failed to init SyncObjectServerFacade", e2);
        } catch (NoSuchMethodException e3) {
            throw new RealmException("Failed to init SyncObjectServerFacade", e3);
        } catch (InvocationTargetException e4) {
            throw new RealmException("Failed to init SyncObjectServerFacade", e4.getTargetException());
        }
    }

    public static i c(boolean z) {
        return z ? b : a;
    }

    public static i e() {
        i iVar = b;
        return iVar != null ? iVar : a;
    }

    public Object[] d(U u) {
        return new Object[19];
    }

    public String f(U u) {
        return null;
    }

    public String g(U u) {
        return null;
    }

    public void b(U u) {
    }

    public void i(U u) {
    }

    public void j(OsRealmConfig osRealmConfig) {
    }

    public void a(M m, U u) {
    }

    public void h(Context context, String str, a aVar, b bVar) {
    }
}

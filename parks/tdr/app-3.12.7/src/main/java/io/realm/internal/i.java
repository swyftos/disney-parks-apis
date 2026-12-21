package io.realm.internal;

import android.content.Context;
import io.realm.M;
import io.realm.U;
import io.realm.exceptions.RealmException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: ObjectServerFacade.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final i f34836a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static i f34837b;

    /* JADX INFO: compiled from: ObjectServerFacade.java */
    public interface a {
    }

    /* JADX INFO: compiled from: ObjectServerFacade.java */
    public interface b {
    }

    static {
        f34837b = null;
        try {
            f34837b = (i) Class.forName("io.realm.internal.SyncObjectServerFacade").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (ClassNotFoundException unused) {
        } catch (IllegalAccessException e10) {
            throw new RealmException("Failed to init SyncObjectServerFacade", e10);
        } catch (InstantiationException e11) {
            throw new RealmException("Failed to init SyncObjectServerFacade", e11);
        } catch (NoSuchMethodException e12) {
            throw new RealmException("Failed to init SyncObjectServerFacade", e12);
        } catch (InvocationTargetException e13) {
            throw new RealmException("Failed to init SyncObjectServerFacade", e13.getTargetException());
        }
    }

    public static i c(boolean z10) {
        return z10 ? f34837b : f34836a;
    }

    public static i e() {
        i iVar = f34837b;
        return iVar != null ? iVar : f34836a;
    }

    public Object[] d(U u10) {
        return new Object[19];
    }

    public String f(U u10) {
        return null;
    }

    public String g(U u10) {
        return null;
    }

    public void b(U u10) {
    }

    public void i(U u10) {
    }

    public void j(OsRealmConfig osRealmConfig) {
    }

    public void a(M m10, U u10) {
    }

    public void h(Context context, String str, a aVar, b bVar) {
    }
}

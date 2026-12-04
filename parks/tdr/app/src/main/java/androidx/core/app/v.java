package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: TaskStackBuilder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class v implements Iterable<Intent> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<Intent> f8545a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f8546b;

    /* JADX INFO: compiled from: TaskStackBuilder.java */
    public interface a {
        Intent y();
    }

    private v(Context context) {
        this.f8546b = context;
    }

    public static v i(Context context) {
        return new v(context);
    }

    public v a(Intent intent) {
        this.f8545a.add(intent);
        return this;
    }

    public v d(Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            component = intent.resolveActivity(this.f8546b.getPackageManager());
        }
        if (component != null) {
            h(component);
        }
        a(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public v g(Activity activity) {
        Intent intentY = activity instanceof a ? ((a) activity).y() : null;
        if (intentY == null) {
            intentY = g.a(activity);
        }
        if (intentY != null) {
            ComponentName component = intentY.getComponent();
            if (component == null) {
                component = intentY.resolveActivity(this.f8546b.getPackageManager());
            }
            h(component);
            a(intentY);
        }
        return this;
    }

    public v h(ComponentName componentName) {
        int size = this.f8545a.size();
        try {
            Intent intentB = g.b(this.f8546b, componentName);
            while (intentB != null) {
                this.f8545a.add(size, intentB);
                intentB = g.b(this.f8546b, intentB.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e5) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e5);
        }
    }

    @Override // java.lang.Iterable
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.f8545a.iterator();
    }

    public Intent j(int i5) {
        return this.f8545a.get(i5);
    }

    public int k() {
        return this.f8545a.size();
    }

    public void n() {
        r(null);
    }

    public void r(Bundle bundle) {
        if (this.f8545a.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) this.f8545a.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (androidx.core.content.a.h(this.f8546b, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.f8546b.startActivity(intent);
    }
}

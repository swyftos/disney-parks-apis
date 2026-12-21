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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class v implements Iterable<Intent> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<Intent> f17897a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f17898b;

    /* JADX INFO: compiled from: TaskStackBuilder.java */
    public interface a {
        Intent z();
    }

    private v(Context context) {
        this.f17898b = context;
    }

    public static v i(Context context) {
        return new v(context);
    }

    public v a(Intent intent) {
        this.f17897a.add(intent);
        return this;
    }

    public v d(Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            component = intent.resolveActivity(this.f17898b.getPackageManager());
        }
        if (component != null) {
            h(component);
        }
        a(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public v g(Activity activity) {
        Intent intentZ = activity instanceof a ? ((a) activity).z() : null;
        if (intentZ == null) {
            intentZ = g.a(activity);
        }
        if (intentZ != null) {
            ComponentName component = intentZ.getComponent();
            if (component == null) {
                component = intentZ.resolveActivity(this.f17898b.getPackageManager());
            }
            h(component);
            a(intentZ);
        }
        return this;
    }

    public v h(ComponentName componentName) {
        int size = this.f17897a.size();
        try {
            Intent intentB = g.b(this.f17898b, componentName);
            while (intentB != null) {
                this.f17897a.add(size, intentB);
                intentB = g.b(this.f17898b, intentB.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e10);
        }
    }

    @Override // java.lang.Iterable
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.f17897a.iterator();
    }

    public Intent j(int i10) {
        return this.f17897a.get(i10);
    }

    public int k() {
        return this.f17897a.size();
    }

    public void n() {
        r(null);
    }

    public void r(Bundle bundle) {
        if (this.f17897a.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) this.f17897a.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (androidx.core.content.a.h(this.f17898b, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.f17898b.startActivity(intent);
    }
}

package p019b4;

import Ua.s;
import android.content.Intent;
import com.disney.id.android.C2552p;
import java.lang.reflect.Field;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: compiled from: ActivityFlagParser.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u000f\u001a\u00020\t8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\n \u0010*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011¨\u0006\u0013"}, d2 = {"Lb4/a;", "", "<init>", "()V", "", "overrideFlags", "", "a", "(I)Ljava/lang/String;", "LX3/a;", "LX3/a;", "b", "()LX3/a;", "setLogger$OneID_release", "(LX3/a;)V", "logger", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "TAG", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public X3.a logger;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String TAG = C2552p.class.getSimpleName();

    public final String a(int overrideFlags) {
        Field[] declaredFields = Intent.class.getDeclaredFields();
        C4448t.e(declaredFields, "Intent::class.java.declaredFields");
        StringBuilder sb2 = new StringBuilder("flagNames(");
        if (overrideFlags == 0) {
            sb2.append("NO_FLAG)");
            String string = sb2.toString();
            C4448t.e(string, "stringBuilder.toString()");
            return string;
        }
        for (Field field : declaredFields) {
            String name = field.getName();
            C4448t.e(name, "field.name");
            if (s.N(name, "FLAG_", false, 2, null)) {
                try {
                    if ((field.getInt(null) | overrideFlags) == overrideFlags) {
                        sb2.append(field.getName());
                        sb2.append("|");
                    }
                } catch (Exception e10) {
                    X3.a aVarB = b();
                    String TAG = this.TAG;
                    C4448t.e(TAG, "TAG");
                    aVarB.b(TAG, "Failed to get Activity Flags associated with id " + overrideFlags, e10);
                }
            }
        }
        sb2.replace(sb2.length() - 1, sb2.length(), ")");
        String string2 = sb2.toString();
        C4448t.e(string2, "stringBuilder.toString()");
        return string2;
    }

    public final X3.a b() {
        X3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        C4448t.w("logger");
        return null;
    }
}

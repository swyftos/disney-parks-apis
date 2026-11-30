package rrdmyaixwdidvtq;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import jq0.i1;
import jq0.z0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/inmobile/sse/core/ids/GsfIdProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGsfIdProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GsfIdProvider.kt\ncom/inmobile/sse/core/ids/GsfIdProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n1#2:35\n*E\n"})
public final class g0 extends jq0.d<String> {
    public static int i = 15;
    public static int j = 1;
    public static int k = 2;
    public static int l;

    @NotNull
    private final Context h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(@NotNull Context context) {
        super(a.b.a.e(), null, 2, null);
        Intrinsics.checkNotNullParameter(context, "appContext");
        this.h = context;
    }

    public static int i() {
        return 13;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005f  */
    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    @Override // jq0.d
    @Nullable
    public Object f(@NotNull Continuation<? super String> continuation) {
        String string;
        String hexString;
        int i2;
        if (z0.e(this.h, "com.google.android.providers.gsf.permission.READ_GSERVICES")) {
            Cursor cursorQuery = this.h.getContentResolver().query(Uri.parse("content://com.google.android.gsf.gservices"), null, null, new String[]{"android_id"}, null);
            int i3 = i;
            if (((j + i3) * i3) % k != l) {
                i = i();
                l = i();
            }
            if (cursorQuery != null) {
                try {
                    Cursor cursor = (!cursorQuery.moveToFirst() || cursorQuery.isNull(1)) ? null : cursorQuery;
                    if (cursor != null) {
                        string = cursor.getString(1);
                    } else {
                        i2 = i;
                        if ((i2 * (j + i2)) % k != 0) {
                            i = i();
                            j = i();
                        }
                        string = null;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(cursorQuery, th);
                        throw th2;
                    }
                }
            } else {
                i2 = i;
                if ((i2 * (j + i2)) % k != 0) {
                    i = i();
                    j = i();
                }
                string = null;
            }
            CloseableKt.closeFinally(cursorQuery, (Throwable) null);
        } else {
            string = null;
        }
        if (string != null && (hexString = Long.toHexString(Long.parseLong(string))) != null) {
            int i4 = i();
            if ((i4 * (j + i4)) % k != 0) {
                i = 95;
                l = 77;
            }
            String strF = i1.f(hexString, new int[]{89, 231, 225, 55});
            if (strF != null) {
                return i1.e(strF);
            }
        }
        return null;
    }
}

package rrdmyaixwdidvtq;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πππλπλπ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"Lcom/inmobile/sse/core/ids/GsfIdProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "", "appContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGsfIdProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GsfIdProvider.kt\ncom/inmobile/sse/core/ids/GsfIdProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n1#2:35\n*E\n"})
public final class C0551 extends AbstractC0306<String> {

    /* JADX INFO: renamed from: Ъ042AЪ042AЪ042A042A, reason: contains not printable characters */
    public static int f3922042A042A042A042A = 1;

    /* JADX INFO: renamed from: ЪЪ042A042AЪ042A042A, reason: contains not printable characters */
    public static int f3923042A042A042A042A = 2;

    /* JADX INFO: renamed from: ЪЪЪ042AЪ042A042A, reason: contains not printable characters */
    public static int f3924042A042A042A = 15;

    /* JADX INFO: renamed from: ЪЪЪЪ042A042A042A, reason: contains not printable characters */
    public static int f3925042A042A042A;

    /* JADX INFO: renamed from: ББ0411Б0411ББ, reason: contains not printable characters */
    private final Context f392604110411;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0551(Context appContext) {
        super(C0291.C0293.f2743046304630463.m9276045404540454(), null, 2, null);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.f392604110411 = appContext;
    }

    /* JADX INFO: renamed from: Ъ042A042A042AЪ042A042A, reason: contains not printable characters */
    public static int m10467042A042A042A042A042A() {
        return 13;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005f  */
    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    @Override // rrdmyaixwdidvtq.AbstractC0306
    /* JADX INFO: renamed from: Ѥ0464046404640464ѤѤ */
    public Object mo92910464046404640464(Continuation<? super String> continuation) {
        String string;
        String hexString;
        int i;
        if (C0674.m11079047F(this.f392604110411, "com.google.android.providers.gsf.permission.READ_GSERVICES")) {
            Cursor cursorQuery = this.f392604110411.getContentResolver().query(Uri.parse("content://com.google.android.gsf.gservices"), null, null, new String[]{"android_id"}, null);
            int i2 = f3924042A042A042A;
            if (((f3922042A042A042A042A + i2) * i2) % f3923042A042A042A042A != f3925042A042A042A) {
                f3924042A042A042A = m10467042A042A042A042A042A();
                f3925042A042A042A = m10467042A042A042A042A042A();
            }
            if (cursorQuery != null) {
                try {
                    Cursor cursor = (!cursorQuery.moveToFirst() || cursorQuery.isNull(1)) ? null : cursorQuery;
                    if (cursor != null) {
                        string = cursor.getString(1);
                    } else {
                        i = f3924042A042A042A;
                        if ((i * (f3922042A042A042A042A + i)) % f3923042A042A042A042A != 0) {
                            f3924042A042A042A = m10467042A042A042A042A042A();
                            f3922042A042A042A042A = m10467042A042A042A042A042A();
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
                i = f3924042A042A042A;
                if ((i * (f3922042A042A042A042A + i)) % f3923042A042A042A042A != 0) {
                    f3924042A042A042A = m10467042A042A042A042A042A();
                    f3922042A042A042A042A = m10467042A042A042A042A042A();
                }
                string = null;
            }
            CloseableKt.closeFinally(cursorQuery, null);
        } else {
            string = null;
        }
        if (string != null && (hexString = Long.toHexString(Long.parseLong(string))) != null) {
            int iM10467042A042A042A042A042A = m10467042A042A042A042A042A();
            if ((iM10467042A042A042A042A042A * (f3922042A042A042A042A + iM10467042A042A042A042A042A)) % f3923042A042A042A042A != 0) {
                f3924042A042A042A = 95;
                f3925042A042A042A = 77;
            }
            String strM11264047F047F047F047F = C0709.m11264047F047F047F047F(hexString, new int[]{89, 231, 225, 55});
            if (strM11264047F047F047F047F != null) {
                return C0709.m11263047F047F047F047F(strM11264047F047F047F047F);
            }
        }
        return null;
    }
}

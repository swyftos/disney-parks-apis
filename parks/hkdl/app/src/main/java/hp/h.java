package hp;

import com.couchbase.lite.Query;
import com.disney.wdpro.dash.dash_secure.DashSecureConfig;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002By\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012:\b\u0002\u0010\u0014\u001a4\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\r\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00192\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010$R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010%R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010&R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010'R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010(RF\u0010\u0014\u001a4\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010)R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010*¨\u0006+"}, d2 = {"Lhp/h;", "T", "Ljs/g;", "", "docId", "Lep/i;", "channel", "Ljava/lang/Class;", "clazz", "Lep/m;", "dbManager", "Lcom/disney/wdpro/dash/dash_secure/b;", "dashSecureConfig", "Lkotlin/Function2;", "Lep/w;", "Lkotlin/ParameterName;", "name", "database", "metaId", "Lcom/couchbase/lite/Query;", "query", "Lkp/d;", "cbAuthStorage", "<init>", "(Ljava/lang/String;Lep/i;Ljava/lang/Class;Lep/m;Lcom/disney/wdpro/dash/dash_secure/b;Lkotlin/jvm/functions/Function2;Lkp/d;)V", "Ldp/g;", "c", "()Ldp/g;", "d", "(Ljava/lang/String;)Ldp/g;", "a", "()Ljava/lang/String;", "e", "(Ljava/lang/String;)Ljava/lang/String;", "b", "()Lep/w;", "Ljava/lang/String;", "Lep/i;", "Ljava/lang/Class;", "Lep/m;", "Lcom/disney/wdpro/dash/dash_secure/b;", "Lkotlin/jvm/functions/Function2;", "Lkp/d;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class h<T> implements js.g<T> {
    private final kp.d cbAuthStorage;
    private final ln0.i channel;
    private final Class<T> clazz;
    private final DashSecureConfig dashSecureConfig;
    private final ln0.m dbManager;
    private final String docId;
    private final Function2<ln0.w, String, Query> query;

    /* JADX WARN: Multi-variable type inference failed */
    public h(String str, ln0.i iVar, Class<T> cls, ln0.m mVar, DashSecureConfig dashSecureConfig, Function2<? super ln0.w, ? super String, ? extends Query> function2, kp.d dVar) {
        Intrinsics.checkNotNullParameter(str, "docId");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        Intrinsics.checkNotNullParameter(cls, "clazz");
        Intrinsics.checkNotNullParameter(mVar, "dbManager");
        Intrinsics.checkNotNullParameter(dashSecureConfig, "dashSecureConfig");
        Intrinsics.checkNotNullParameter(dVar, "cbAuthStorage");
        this.docId = str;
        this.channel = iVar;
        this.clazz = cls;
        this.dbManager = mVar;
        this.dashSecureConfig = dashSecureConfig;
        this.query = function2;
        this.cbAuthStorage = dVar;
    }

    @Override // js.g
    /* JADX INFO: renamed from: a */
    public String getMetaId() {
        return e(this.docId);
    }

    public final ln0.w b() {
        return this.dbManager.d(this.dashSecureConfig.getDatabaseName());
    }

    public dp.g<T> c() {
        return d(this.docId);
    }

    public dp.g<T> d(String docId) {
        dp.g<T> document;
        Intrinsics.checkNotNullParameter(docId, "docId");
        ln0.w wVarB = b();
        if (!this.cbAuthStorage.b().get()) {
            return null;
        }
        if (wVarB == null) {
            Objects.toString(wVarB);
            return null;
        }
        String strE = e(docId);
        Function2<ln0.w, String, Query> function2 = this.query;
        if (function2 != null) {
            document = new ln0.g<>((Query) function2.invoke(wVarB, strE), this.clazz, null, null, 12, null);
        } else {
            document = wVarB.getDocument(strE, this.clazz, null);
            Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        }
        wVarB.I();
        return document;
    }

    public String e(String docId) {
        Intrinsics.checkNotNullParameter(docId, "docId");
        ln0.w wVarB = b();
        String strA = this.cbAuthStorage.a();
        if (wVarB != null && strA != null) {
            String strL = wVarB.L(strA, docId, this.channel);
            Intrinsics.checkNotNull(strL);
            return strL;
        }
        String str = "DASH-SECURE: CBDashSecurePrivateDao: DocumentMetaId error: database: " + wVarB + ", swId: " + strA;
        new Throwable(str);
        return str;
    }
}

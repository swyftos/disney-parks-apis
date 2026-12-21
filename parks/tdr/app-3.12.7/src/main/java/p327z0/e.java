package p327z0;

import Ia.f;
import Xa.L;
import java.io.File;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4448t;
import p275v0.C5349i;
import p275v0.D;
import p275v0.InterfaceC5346f;
import p275v0.InterfaceC5348h;
import p275v0.n;
import p288w0.b;

/* JADX INFO: compiled from: PreferenceDataStoreFactory.jvmAndroid.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JU\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011JU\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00122\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lz0/e;", "", "<init>", "()V", "Lw0/b;", "Lz0/f;", "corruptionHandler", "", "Lv0/f;", "migrations", "LXa/L;", "scope", "Lkotlin/Function0;", "Ljava/io/File;", "produceFile", "Lv0/h;", "b", "(Lw0/b;Ljava/util/List;LXa/L;LKa/a;)Lv0/h;", "Lv0/D;", "storage", "a", "(Lv0/D;Lw0/b;Ljava/util/List;LXa/L;)Lv0/h;", "datastore-preferences-core_release"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f61239a = new e();

    /* JADX INFO: compiled from: PreferenceDataStoreFactory.jvmAndroid.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ljava/io/File;", "a", "()Ljava/io/File;"}, k = 3, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0})
    static final class a extends AbstractC4450v implements Ka.a<File> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ka.a<File> f61240a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Ka.a<? extends File> aVar) {
            super(0);
            this.f61240a = aVar;
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final File invoke() {
            File fileInvoke = this.f61240a.invoke();
            if (C4448t.a(f.g(fileInvoke), "preferences_pb")) {
                File absoluteFile = fileInvoke.getAbsoluteFile();
                C4448t.e(absoluteFile, "file.absoluteFile");
                return absoluteFile;
            }
            throw new IllegalStateException(("File extension for file: " + fileInvoke + " does not match required extension for Preferences file: preferences_pb").toString());
        }
    }

    private e() {
    }

    public final InterfaceC5348h<f> a(D<f> storage, b<f> corruptionHandler, List<? extends InterfaceC5346f<f>> migrations, L scope) {
        C4448t.f(storage, "storage");
        C4448t.f(migrations, "migrations");
        C4448t.f(scope, "scope");
        return new d(C5349i.f56861a.a(storage, corruptionHandler, migrations, scope));
    }

    public final InterfaceC5348h<f> b(b<f> corruptionHandler, List<? extends InterfaceC5346f<f>> migrations, L scope, Ka.a<? extends File> produceFile) {
        C4448t.f(migrations, "migrations");
        C4448t.f(scope, "scope");
        C4448t.f(produceFile, "produceFile");
        return new d(a(new n(h.f61244a, null, new a(produceFile), 2, null), corruptionHandler, migrations, scope));
    }
}

package ca0;

import android.os.Bundle;
import com.google.android.gms.internal.playcore_age_signals.zzd;
import com.google.android.gms.internal.playcore_age_signals.zzo;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class k extends da0.b.a {
    final zzd a;
    final TaskCompletionSource b;
    final /* synthetic */ l c;

    k(l lVar, TaskCompletionSource taskCompletionSource) {
        Objects.requireNonNull(lVar);
        this.c = lVar;
        this.a = new zzd("OnCheckAgeSignalsCallback");
        this.b = taskCompletionSource;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // da0.b
    public final void i(Bundle bundle) {
        zzo zzoVar = this.c.c;
        TaskCompletionSource taskCompletionSource = this.b;
        zzoVar.zzu(taskCompletionSource);
        int i = bundle.getInt("error.code");
        this.a.zza("onError(%d)", Integer.valueOf(i));
        taskCompletionSource.trySetException(new a(i));
    }

    @Override // da0.b
    public final void q(Bundle bundle) {
        zzo zzoVar = this.c.c;
        TaskCompletionSource taskCompletionSource = this.b;
        zzoVar.zzu(taskCompletionSource);
        this.a.zzc("onCompleteCheckAgeSignals", new Object[0]);
        taskCompletionSource.trySetResult(e.h(bundle));
    }
}

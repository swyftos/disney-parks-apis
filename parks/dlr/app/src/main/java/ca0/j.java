package ca0;

import android.os.RemoteException;
import com.google.android.gms.internal.playcore_age_signals.zze;
import com.google.android.gms.internal.playcore_age_signals.zzp;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class j extends zze {
    final /* synthetic */ TaskCompletionSource a;
    final /* synthetic */ d b;
    final /* synthetic */ l c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    j(l lVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, d dVar) {
        super(taskCompletionSource);
        this.a = taskCompletionSource2;
        this.b = dVar;
        Objects.requireNonNull(lVar);
        this.c = lVar;
    }

    @Override // com.google.android.gms.internal.playcore_age_signals.zze
    public final void zza(Exception exc) {
        if (exc instanceof zzp) {
            super.zza(new a(-5));
        } else {
            super.zza(exc);
        }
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
    @Override // com.google.android.gms.internal.playcore_age_signals.zze
    protected final void zzb() {
        try {
            l lVar = this.c;
            ((da0.a) lVar.c.zze()).e(lVar.b.getPackageName(), l.b(), new k(lVar, this.a));
        } catch (RemoteException e) {
            l.d.zzb(e, "checkAgeSignals(%s)", this.b);
            this.a.trySetException(new a(-100));
        }
    }
}

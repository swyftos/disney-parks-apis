package jb;

import apptentive.com.android.feedback.Apptentive;
import hb.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0010\u0010\u0018¨\u0006\u0019"}, d2 = {"Ljb/c;", "", "model", "Lib/c;", "modelEqualityDelegate", "Lhb/s;", "imageLoader", "<init>", "(Ljava/lang/Object;Lib/c;Lhb/s;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "Lib/c;", "c", "()Lib/c;", "Lhb/s;", "()Lhb/s;", "coil-compose-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final Object model;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final n1.c modelEqualityDelegate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final s imageLoader;

    public c(@Nullable Object obj, @NotNull n1.c cVar, @NotNull s sVar) {
        this.model = obj;
        this.modelEqualityDelegate = cVar;
        this.imageLoader = sVar;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final s getImageLoader() {
        return this.imageLoader;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Object getModel() {
        return this.model;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final n1.c getModelEqualityDelegate() {
        return this.modelEqualityDelegate;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof c)) {
            return false;
        }
        c cVar = (c) other;
        return Intrinsics.areEqual(this.modelEqualityDelegate, cVar.modelEqualityDelegate) && this.modelEqualityDelegate.equals(this.model, cVar.model) && Intrinsics.areEqual(this.imageLoader, cVar.imageLoader);
    }

    public int hashCode() {
        return (((this.modelEqualityDelegate.hashCode() * 31) + this.modelEqualityDelegate.hashCode(this.model)) * 31) + this.imageLoader.hashCode();
    }
}

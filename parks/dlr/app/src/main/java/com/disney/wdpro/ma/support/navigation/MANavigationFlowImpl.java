package com.disney.wdpro.ma.support.navigation;

import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003B1\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0001\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0011\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\fJ\u000e\u0010\u0012\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\fJ\u001b\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\b0\u0007HÆ\u0003JJ\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u00002\b\b\u0002\u0010\u0005\u001a\u00028\u00012\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\b0\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0016\u0010\u0004\u001a\u00028\u0000X\u0096\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0005\u001a\u00028\u0001X\u0096\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR&\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\b0\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/support/navigation/MANavigationFlowImpl;", "ScreenType", "ScreenAction", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "startingScreenType", "startingAction", "path", "", "Lcom/disney/wdpro/ma/support/navigation/MANavigationDirection;", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Set;)V", "getStartingScreenType", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getStartingAction", "getPath", "()Ljava/util/Set;", "component1", "component2", "component3", "copy", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Set;)Lcom/disney/wdpro/ma/support/navigation/MANavigationFlowImpl;", "equals", "", "other", "", "hashCode", "", "toString", "", "ma-navigation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MANavigationFlowImpl<ScreenType, ScreenAction> implements MANavigationFlow<ScreenType, ScreenAction> {

    @NotNull
    private final Set<MANavigationDirection<ScreenType, ScreenType>> path;
    private final ScreenAction startingAction;
    private final ScreenType startingScreenType;

    public MANavigationFlowImpl(ScreenType screentype, ScreenAction screenaction, @NotNull Set<MANavigationDirection<ScreenType, ScreenType>> set) {
        Intrinsics.checkNotNullParameter(set, "path");
        this.startingScreenType = screentype;
        this.startingAction = screenaction;
        this.path = set;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MANavigationFlowImpl copy$default(MANavigationFlowImpl mANavigationFlowImpl, Object obj, Object obj2, Set set, int i, Object obj3) {
        if ((i & 1) != 0) {
            obj = mANavigationFlowImpl.startingScreenType;
        }
        if ((i & 2) != 0) {
            obj2 = mANavigationFlowImpl.startingAction;
        }
        if ((i & 4) != 0) {
            set = mANavigationFlowImpl.path;
        }
        return mANavigationFlowImpl.copy(obj, obj2, set);
    }

    public final ScreenType component1() {
        return this.startingScreenType;
    }

    public final ScreenAction component2() {
        return this.startingAction;
    }

    @NotNull
    public final Set<MANavigationDirection<ScreenType, ScreenType>> component3() {
        return this.path;
    }

    @NotNull
    public final MANavigationFlowImpl<ScreenType, ScreenAction> copy(ScreenType startingScreenType, ScreenAction startingAction, @NotNull Set<MANavigationDirection<ScreenType, ScreenType>> path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new MANavigationFlowImpl<>(startingScreenType, startingAction, path);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MANavigationFlowImpl)) {
            return false;
        }
        MANavigationFlowImpl mANavigationFlowImpl = (MANavigationFlowImpl) other;
        return Intrinsics.areEqual(this.startingScreenType, mANavigationFlowImpl.startingScreenType) && Intrinsics.areEqual(this.startingAction, mANavigationFlowImpl.startingAction) && Intrinsics.areEqual(this.path, mANavigationFlowImpl.path);
    }

    @Override // com.disney.wdpro.ma.support.navigation.MANavigationFlow
    @NotNull
    public Set<MANavigationDirection<ScreenType, ScreenType>> getPath() {
        return this.path;
    }

    @Override // com.disney.wdpro.ma.support.navigation.MANavigationFlow
    public ScreenAction getStartingAction() {
        return this.startingAction;
    }

    @Override // com.disney.wdpro.ma.support.navigation.MANavigationFlow
    public ScreenType getStartingScreenType() {
        return this.startingScreenType;
    }

    public int hashCode() {
        ScreenType screentype = this.startingScreenType;
        int iHashCode = (screentype == null ? 0 : screentype.hashCode()) * 31;
        ScreenAction screenaction = this.startingAction;
        return ((iHashCode + (screenaction != null ? screenaction.hashCode() : 0)) * 31) + this.path.hashCode();
    }

    @NotNull
    public String toString() {
        return "MANavigationFlowImpl(startingScreenType=" + this.startingScreenType + ", startingAction=" + this.startingAction + ", path=" + this.path + ")";
    }
}

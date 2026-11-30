package com.disney.wdpro.ma.support.navigation;

import android.os.Bundle;
import androidx.appcompat.app.d;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u00020\u0004BO\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\t\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b\u0012\b\b\u0003\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0011*\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0011*\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0018\u0010\u0019J>\u0010 \u001a\u00020\u0017\"\n\b\u0003\u0010\u001a\u0018\u0001*\u00028\u00012\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u00112\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00020\u001eH\u0086\b¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010%R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b'\u0010(R)\u0010\n\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b*\u0010+R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010,R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010-¨\u0006."}, d2 = {"Lcom/disney/wdpro/ma/support/navigation/MANavigationActivityDelegate;", "ScreenType", "Action", "ActionModifier", "Lcom/disney/wdpro/ma/support/navigation/MANavigationDelegate;", "Landroidx/appcompat/app/d;", "activity", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine;", "navigationMachine", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "path", "", "fragmentContainerId", "<init>", "(Landroidx/appcompat/app/d;Lcom/disney/wdpro/aligator/c;Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine;Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;I)V", "Ljava/lang/Class;", "getClassToPopTo", "(Landroidx/appcompat/app/d;)Ljava/lang/Class;", "getCurrentFragmentClass", "Landroid/os/Bundle;", "savedInstanceState", "", "init", "(Landroid/os/Bundle;)V", "T", "currentClass", "Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;", "graphAction", "", "actionModifiers", "handleAction", "(Ljava/lang/Class;Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;Ljava/util/List;)V", "", "onBack", "()Z", "Landroidx/appcompat/app/d;", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine;", "getNavigationMachine", "()Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "I", "ma-navigation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MANavigationActivityDelegate<ScreenType, Action, ActionModifier> implements MANavigationDelegate {

    @NotNull
    private final d activity;
    private final int fragmentContainerId;

    @NotNull
    private final MANavigationStateMachine<ScreenType, Action, ActionModifier> navigationMachine;

    @NotNull
    private final c navigator;

    @NotNull
    private final MANavigationFlow<ScreenType, Action> path;

    public MANavigationActivityDelegate(@NotNull d dVar, @NotNull c cVar, @NotNull MANavigationStateMachine<ScreenType, Action, ActionModifier> mANavigationStateMachine, @NotNull MANavigationFlow<ScreenType, Action> mANavigationFlow, int i) {
        Intrinsics.checkNotNullParameter(dVar, "activity");
        Intrinsics.checkNotNullParameter(cVar, "navigator");
        Intrinsics.checkNotNullParameter(mANavigationStateMachine, "navigationMachine");
        Intrinsics.checkNotNullParameter(mANavigationFlow, "path");
        this.activity = dVar;
        this.navigator = cVar;
        this.navigationMachine = mANavigationStateMachine;
        this.path = mANavigationFlow;
        this.fragmentContainerId = i;
    }

    private final Class<?> getClassToPopTo(d dVar) {
        return this.navigationMachine.navigateBack(getCurrentFragmentClass(dVar));
    }

    private final Class<?> getCurrentFragmentClass(d dVar) {
        Fragment fragmentN0 = dVar.getSupportFragmentManager().n0(this.fragmentContainerId);
        if (fragmentN0 != null) {
            return fragmentN0.getClass();
        }
        return null;
    }

    @NotNull
    public final MANavigationStateMachine<ScreenType, Action, ActionModifier> getNavigationMachine() {
        return this.navigationMachine;
    }

    @NotNull
    public final c getNavigator() {
        return this.navigator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ <T extends Action> void handleAction(Class<?> currentClass, MAGraphAction graphAction, List<? extends ActionModifier> actionModifiers) {
        Intrinsics.checkNotNullParameter(currentClass, "currentClass");
        Intrinsics.checkNotNullParameter(graphAction, "graphAction");
        Intrinsics.checkNotNullParameter(actionModifiers, "actionModifiers");
        Intrinsics.reifiedOperationMarker(3, "T");
        if (graphAction != 0) {
            getNavigationMachine().getNextNavState(currentClass, graphAction, actionModifiers).navigate(getNavigator());
        } else if (graphAction instanceof BackAction) {
            onBack();
        } else {
            graphAction.getClass();
        }
    }

    public final void init(@Nullable Bundle savedInstanceState) {
        if (savedInstanceState == null) {
            MANavigationStateMachine.getNextNavState$default(this.navigationMachine, null, this.path.getStartingAction(), null, 4, null).navigate(this.navigator);
        }
    }

    @Override // com.disney.wdpro.ma.support.navigation.MANavigationDelegate
    public boolean onBack() {
        if (com.disney.wdpro.commons.utils.c.a(this.activity)) {
            return true;
        }
        Class<?> classToPopTo = getClassToPopTo(this.activity);
        if (classToPopTo != null) {
            this.activity.getSupportFragmentManager().n1(classToPopTo.getSimpleName(), 0);
            return true;
        }
        ScreenType screenTypeFromClass = this.navigationMachine.getScreenTypeFromClass(getCurrentFragmentClass(this.activity));
        if (Intrinsics.areEqual(this.path.getStartingScreenType(), screenTypeFromClass) || (this.navigationMachine.getNavigationHistory().size() == 1 && this.navigationMachine.getNavigationHistory().contains(screenTypeFromClass))) {
            this.activity.finish();
            return true;
        }
        if (this.navigationMachine.getNavigationHistory().size() > 0) {
            this.navigationMachine.getNavigationHistory().pop();
        } else {
            this.activity.getSupportFragmentManager().l1();
        }
        return false;
    }

    public /* synthetic */ MANavigationActivityDelegate(d dVar, c cVar, MANavigationStateMachine mANavigationStateMachine, MANavigationFlow mANavigationFlow, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, cVar, mANavigationStateMachine, mANavigationFlow, (i2 & 16) != 0 ? R.id.fragment_container : i);
    }
}

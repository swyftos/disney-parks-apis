package com.disney.wdpro.ma.support.navigation;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u00020\u0004:\u00010B\u0019\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u0017\u001a\u00028\u00012\u0006\u0010\u0018\u001a\u00028\u00012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00020\u001aH&¢\u0006\u0002\u0010\u001bJ\u001b\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010\u0018\u001a\u00028\u0001H&¢\u0006\u0002\u0010\u001eJ7\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\f\u0010 \u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b2\u0006\u0010\u0018\u001a\u00028\u00012\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00020\u001a¢\u0006\u0002\u0010!J\u001f\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00018\u00002\u0006\u0010%\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010&J\u001a\u0010'\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b2\f\u0010 \u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000bJ\u001b\u0010(\u001a\u0004\u0018\u00018\u00002\f\u0010 \u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b¢\u0006\u0002\u0010)J+\u0010*\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u00102\b\u0010$\u001a\u0004\u0018\u00018\u00002\u0006\u0010%\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010+J-\u0010,\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00102\b\u0010$\u001a\u0004\u0018\u00018\u00002\u0006\u0010%\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010+J\u001f\u0010-\u001a\u0006\u0012\u0002\b\u00030\u000b\"\u0004\b\u0003\u0010\u00012\u0006\u0010.\u001a\u0002H\u0001H\u0004¢\u0006\u0002\u0010/R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\t\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u0004\u0012\u00028\u00000\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR$\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u00100\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u00061"}, d2 = {"Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine;", "ScreenType", "Action", "ActionModifier", "", "listener", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine$MANavigationListener;", "<init>", "(Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine$MANavigationListener;)V", "classToScreenTypeMap", "", "Ljava/lang/Class;", "getClassToScreenTypeMap", "()Ljava/util/Map;", "navigationPath", "", "Lcom/disney/wdpro/ma/support/navigation/MANavigationDirection;", "getNavigationPath", "()Ljava/util/Set;", "navigationHistory", "Ljava/util/Stack;", "getNavigationHistory", "()Ljava/util/Stack;", "reduceAction", "action", "actionModifiers", "", "(Ljava/lang/Object;Ljava/util/List;)Ljava/lang/Object;", "transformActionToState", "Lcom/disney/wdpro/ma/support/navigation/MANavigationState;", "(Ljava/lang/Object;)Lcom/disney/wdpro/ma/support/navigation/MANavigationState;", "getNextNavState", "clazz", "(Ljava/lang/Class;Ljava/lang/Object;Ljava/util/List;)Lcom/disney/wdpro/ma/support/navigation/MANavigationState;", "getDirectionType", "Lcom/disney/wdpro/ma/support/navigation/MANavigationDirectionType;", "currentScreen", "nextScreen", "(Ljava/lang/Object;Ljava/lang/Object;)Lcom/disney/wdpro/ma/support/navigation/MANavigationDirectionType;", "navigateBack", "getScreenTypeFromClass", "(Ljava/lang/Class;)Ljava/lang/Object;", "validateNavigation", "(Ljava/lang/Object;Ljava/lang/Object;)Lcom/disney/wdpro/ma/support/navigation/MANavigationDirection;", "getDirection", "getClassForScreenType", "screenType", "(Ljava/lang/Object;)Ljava/lang/Class;", "MANavigationListener", "ma-navigation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMANavigationStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MANavigationStateMachine.kt\ncom/disney/wdpro/ma/support/navigation/MANavigationStateMachine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,144:1\n1#2:145\n*E\n"})
public abstract class MANavigationStateMachine<ScreenType, Action, ActionModifier> {

    @Nullable
    private final MANavigationListener<ScreenType> listener;

    @NotNull
    private final Stack<ScreenType> navigationHistory;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0003\u0010\u00012\u00020\u0002J'\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00018\u00032\u0006\u0010\u0006\u001a\u00028\u00032\u0006\u0010\u0007\u001a\u00020\bH&¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine$MANavigationListener;", "ScreenType", "", "onNavigation", "", "beforeScreenType", "afterScreenType", "directionType", "Lcom/disney/wdpro/ma/support/navigation/MANavigationDirectionType;", "(Ljava/lang/Object;Ljava/lang/Object;Lcom/disney/wdpro/ma/support/navigation/MANavigationDirectionType;)V", "ma-navigation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface MANavigationListener<ScreenType> {
        void onNavigation(@Nullable ScreenType beforeScreenType, ScreenType afterScreenType, @NotNull MANavigationDirectionType directionType);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MANavigationStateMachine() {
        MANavigationListener mANavigationListener = null;
        this(mANavigationListener, 1, mANavigationListener);
    }

    private final MANavigationDirection<ScreenType, ScreenType> getDirection(ScreenType currentScreen, ScreenType nextScreen) {
        Object next;
        Iterator<T> it = getNavigationPath().iterator();
        while (it.hasNext()) {
            next = it.next();
            MANavigationDirection mANavigationDirection = (MANavigationDirection) next;
            if (Intrinsics.areEqual(mANavigationDirection.getPath().getFirst(), currentScreen) && Intrinsics.areEqual(mANavigationDirection.getPath().getSecond(), nextScreen)) {
                return (MANavigationDirection) next;
            }
        }
        next = null;
        return (MANavigationDirection) next;
    }

    private final MANavigationDirectionType getDirectionType(ScreenType currentScreen, ScreenType nextScreen) {
        return currentScreen != null ? validateNavigation(currentScreen, nextScreen).getDirectionType() : MANavigationDirectionType.FORWARD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MANavigationState getNextNavState$default(MANavigationStateMachine mANavigationStateMachine, Class cls, Object obj, List list, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getNextNavState");
        }
        if ((i & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        return mANavigationStateMachine.getNextNavState(cls, obj, list);
    }

    private final MANavigationDirection<ScreenType, ScreenType> validateNavigation(ScreenType currentScreen, ScreenType nextScreen) throws UnsupportedOperationException {
        MANavigationDirection<ScreenType, ScreenType> direction = getDirection(currentScreen, nextScreen);
        if (direction != null) {
            return direction;
        }
        throw new UnsupportedOperationException(currentScreen + " to " + nextScreen + " navigation not supported. Please add the pair to the navigationPath if support is desirable");
    }

    @NotNull
    protected final <ScreenType> Class<?> getClassForScreenType(ScreenType screenType) throws UnsupportedOperationException {
        Object next;
        Class<?> cls;
        Iterator<T> it = getClassToScreenTypeMap().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Map.Entry) next).getValue(), screenType));
        Map.Entry entry = (Map.Entry) next;
        if (entry != null && (cls = (Class) entry.getKey()) != null) {
            return cls;
        }
        throw new UnsupportedOperationException("Class not found for screen type: " + screenType);
    }

    @NotNull
    public abstract Map<Class<?>, ScreenType> getClassToScreenTypeMap();

    @NotNull
    public final Stack<ScreenType> getNavigationHistory() {
        return this.navigationHistory;
    }

    @NotNull
    public abstract Set<MANavigationDirection<ScreenType, ScreenType>> getNavigationPath();

    @NotNull
    public final MANavigationState<ScreenType> getNextNavState(@Nullable Class<?> clazz, Action action, @NotNull List<? extends ActionModifier> actionModifiers) {
        Intrinsics.checkNotNullParameter(actionModifiers, "actionModifiers");
        ScreenType screentype = getClassToScreenTypeMap().get(clazz);
        if (!actionModifiers.isEmpty()) {
            action = reduceAction(action, actionModifiers);
        }
        MANavigationState<ScreenType> mANavigationStateTransformActionToState = transformActionToState(action);
        ScreenType screen = mANavigationStateTransformActionToState.getScreen();
        MANavigationDirectionType directionType = getDirectionType(screentype, screen);
        MANavigationListener<ScreenType> mANavigationListener = this.listener;
        if (mANavigationListener != null) {
            mANavigationListener.onNavigation(screentype, screen, directionType);
        }
        if (!mANavigationStateTransformActionToState.shouldExcludeFromNavHistory()) {
            this.navigationHistory.push(screen);
        }
        return mANavigationStateTransformActionToState;
    }

    @Nullable
    public final ScreenType getScreenTypeFromClass(@Nullable Class<?> clazz) {
        return getClassToScreenTypeMap().get(clazz);
    }

    @Nullable
    public final Class<?> navigateBack(@Nullable Class<?> clazz) {
        ScreenType screenTypeFromClass;
        Object next;
        Object next2;
        if (clazz == null || (screenTypeFromClass = getScreenTypeFromClass(clazz)) == null) {
            return null;
        }
        Iterator<T> it = getNavigationPath().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            MANavigationDirection mANavigationDirection = (MANavigationDirection) next;
            if (Intrinsics.areEqual(mANavigationDirection.getPath().getFirst(), screenTypeFromClass) && mANavigationDirection.getDirectionType() == MANavigationDirectionType.BACKWARD && this.navigationHistory.contains(mANavigationDirection.getPath().getSecond())) {
                break;
            }
        }
        MANavigationDirection mANavigationDirection2 = (MANavigationDirection) next;
        if (mANavigationDirection2 == null) {
            return null;
        }
        Iterator<T> it2 = getClassToScreenTypeMap().entrySet().iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!Intrinsics.areEqual(((Map.Entry) next2).getValue(), mANavigationDirection2.getPath().getSecond()));
        Map.Entry entry = (Map.Entry) next2;
        if (entry == null) {
            return null;
        }
        while (this.navigationHistory.size() != 0 && !Intrinsics.areEqual(this.navigationHistory.peek(), entry.getValue())) {
            this.navigationHistory.pop();
        }
        MANavigationListener<ScreenType> mANavigationListener = this.listener;
        if (mANavigationListener != null) {
            mANavigationListener.onNavigation(screenTypeFromClass, (ScreenType) entry.getValue(), MANavigationDirectionType.BACKWARD);
        }
        return (Class) entry.getKey();
    }

    public abstract Action reduceAction(Action action, @NotNull List<? extends ActionModifier> actionModifiers);

    @NotNull
    public abstract MANavigationState<ScreenType> transformActionToState(Action action);

    public MANavigationStateMachine(@Nullable MANavigationListener<ScreenType> mANavigationListener) {
        this.listener = mANavigationListener;
        this.navigationHistory = new Stack<>();
    }

    public /* synthetic */ MANavigationStateMachine(MANavigationListener mANavigationListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : mANavigationListener);
    }
}

package com.disney.wdpro.ma.support.navigation;

import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\u0004\b\u0001\u0010\u0003*\u0004\b\u0002\u0010\u00042\u00020\u0005J1\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\n\u001a\u00028\u00002\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\fH&¢\u0006\u0002\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;", "Action", "Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;", "ActionModifier", "PathType", "", "handleAction", "", "currentClass", "Ljava/lang/Class;", "graphAction", "actionModifiers", "", "(Ljava/lang/Class;Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;Ljava/util/List;)V", "ma-navigation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAGraphActionController<Action extends MAGraphAction, ActionModifier, PathType> {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void handleAction$default(MAGraphActionController mAGraphActionController, Class cls, MAGraphAction mAGraphAction, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleAction");
        }
        if ((i & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        mAGraphActionController.handleAction(cls, mAGraphAction, list);
    }

    void handleAction(@NotNull Class<?> currentClass, @NotNull Action graphAction, @NotNull List<? extends ActionModifier> actionModifiers);
}

package com.disney.wdpro.support.ftue.full_stack.multi;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.ftue.ActionModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.support.ftue.full_stack.multi.g, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u0011\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/disney/wdpro/support/ftue/full_stack/multi/g;", "", "", "id", "Lcom/disney/wdpro/support/ftue/c;", CBSpecialEventsConstants.TITLE, "Lcom/disney/wdpro/support/dashboard/Text;", "description", "Lw70/f;", "stepByStep", "Lcom/disney/wdpro/support/ftue/a;", "action", "", "isComplete", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/support/ftue/c;Lcom/disney/wdpro/support/dashboard/Text;Lw70/f;Lcom/disney/wdpro/support/ftue/a;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "setId", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/support/ftue/c;", "d", "()Lcom/disney/wdpro/support/ftue/c;", "setTitle", "(Lcom/disney/wdpro/support/ftue/c;)V", "Lcom/disney/wdpro/support/dashboard/Text;", "b", "()Lcom/disney/wdpro/support/dashboard/Text;", "setDescription", "(Lcom/disney/wdpro/support/dashboard/Text;)V", "Lw70/f;", "getStepByStep", "()Lw70/f;", "setStepByStep", "(Lw70/f;)V", "Lcom/disney/wdpro/support/ftue/a;", "a", "()Lcom/disney/wdpro/support/ftue/a;", "setAction", "(Lcom/disney/wdpro/support/ftue/a;)V", "Z", "e", "()Z", "setComplete", "(Z)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MultiPermissionItemModel {
    public static final int $stable = 8;

    @NotNull
    private ActionModel action;

    @NotNull
    private Text description;

    @NotNull
    private String id;
    private boolean isComplete;

    @Nullable
    private w70.f stepByStep;

    @NotNull
    private com.disney.wdpro.support.ftue.c title;

    public MultiPermissionItemModel(@NotNull String str, @NotNull com.disney.wdpro.support.ftue.c cVar, @NotNull Text text, @Nullable w70.f fVar, @NotNull ActionModel actionModel, boolean z) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(cVar, CBSpecialEventsConstants.TITLE);
        Intrinsics.checkNotNullParameter(text, "description");
        Intrinsics.checkNotNullParameter(actionModel, "action");
        this.id = str;
        this.title = cVar;
        this.description = text;
        this.stepByStep = fVar;
        this.action = actionModel;
        this.isComplete = z;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ActionModel getAction() {
        return this.action;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Text getDescription() {
        return this.description;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final com.disney.wdpro.support.ftue.c getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsComplete() {
        return this.isComplete;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiPermissionItemModel)) {
            return false;
        }
        MultiPermissionItemModel multiPermissionItemModel = (MultiPermissionItemModel) other;
        return Intrinsics.areEqual(this.id, multiPermissionItemModel.id) && Intrinsics.areEqual(this.title, multiPermissionItemModel.title) && Intrinsics.areEqual(this.description, multiPermissionItemModel.description) && Intrinsics.areEqual(this.stepByStep, multiPermissionItemModel.stepByStep) && Intrinsics.areEqual(this.action, multiPermissionItemModel.action) && this.isComplete == multiPermissionItemModel.isComplete;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31;
        w70.f fVar = this.stepByStep;
        return ((((iHashCode + (fVar == null ? 0 : fVar.hashCode())) * 31) + this.action.hashCode()) * 31) + Boolean.hashCode(this.isComplete);
    }

    @NotNull
    public String toString() {
        return "MultiPermissionItemModel(id=" + this.id + ", title=" + this.title + ", description=" + this.description + ", stepByStep=" + this.stepByStep + ", action=" + this.action + ", isComplete=" + this.isComplete + ")";
    }
}

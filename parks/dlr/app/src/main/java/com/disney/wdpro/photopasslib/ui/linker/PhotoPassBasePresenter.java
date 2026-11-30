package com.disney.wdpro.photopasslib.ui.linker;

import com.disney.wdpro.photopasslib.ui.linker.PhotoPassBaseView;
import com.squareup.otto.StickyEventBus;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00028\u0000¢\u0006\u0002\u0010\u000eJ\u0006\u0010\u0016\u001a\u00020\u0014J\u0006\u0010\u0017\u001a\u00020\u0014R\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u00028\u0000X\u0084.¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR*\u0010\u0010\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000\u0011j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000`\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassBasePresenter;", "View", "Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassBaseView;", "", "bus", "Lcom/squareup/otto/StickyEventBus;", "<init>", "(Lcom/squareup/otto/StickyEventBus;)V", "getBus", "()Lcom/squareup/otto/StickyEventBus;", "view", "getView", "()Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassBaseView;", "setView", "(Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassBaseView;)V", "Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassBaseView;", "presenters", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "attachView", "", "photoPassBaseView", "register", "unregister", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class PhotoPassBasePresenter<View extends PhotoPassBaseView> {
    public static final int $stable = 8;

    @NotNull
    private final StickyEventBus bus;

    @NotNull
    private HashSet<PhotoPassBasePresenter<View>> presenters;
    protected View view;

    public PhotoPassBasePresenter(@NotNull StickyEventBus stickyEventBus) {
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        this.bus = stickyEventBus;
        this.presenters = new HashSet<>();
    }

    public final void attachView(@NotNull View photoPassBaseView) {
        Intrinsics.checkNotNullParameter(photoPassBaseView, "photoPassBaseView");
        setView(photoPassBaseView);
    }

    @NotNull
    protected final StickyEventBus getBus() {
        return this.bus;
    }

    @NotNull
    protected final View getView() {
        View view = this.view;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("view");
        return null;
    }

    public final void register() {
        if (this.presenters.add(this)) {
            this.bus.register(this);
        }
    }

    protected final void setView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.view = view;
    }

    public final void unregister() {
        if (this.presenters.remove(this)) {
            this.bus.unregister(this);
        }
    }
}

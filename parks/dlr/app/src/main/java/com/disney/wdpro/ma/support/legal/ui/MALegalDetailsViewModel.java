package com.disney.wdpro.ma.support.legal.ui;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MAScreenContentRepository;
import com.disney.wdpro.ma.support.legal.ui.adapter.MALegalDetailsViewItemsFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0016B\u001f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\rR\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/support/legal/ui/MALegalDetailsViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/support/legal/ui/adapter/MALegalDetailsViewItemsFactory;", "viewItemsFactory", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MAScreenContentRepository;", "Lcom/disney/wdpro/ma/support/legal/ui/MALegalDetailsScreenContent;", "screenContentRepository", "<init>", "(Lcom/disney/wdpro/ma/support/legal/ui/adapter/MALegalDetailsViewItemsFactory;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MAScreenContentRepository;)V", "", "initialize", "()V", "Lcom/disney/wdpro/ma/support/legal/ui/adapter/MALegalDetailsViewItemsFactory;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MAScreenContentRepository;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/support/legal/ui/MALegalDetailsViewModel$LegalDetailsState;", "_screenState", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "getScreenState", "()Landroidx/lifecycle/m0;", "screenState", "LegalDetailsState", "ma-legal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MALegalDetailsViewModel extends r1 {

    @NotNull
    private r0<LegalDetailsState> _screenState;

    @NotNull
    private final MAScreenContentRepository<MALegalDetailsScreenContent> screenContentRepository;

    @NotNull
    private final MALegalDetailsViewItemsFactory viewItemsFactory;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/legal/ui/MALegalDetailsViewModel$LegalDetailsState;", "", "<init>", "()V", "ContentRetrieved", "LegalError", "Lcom/disney/wdpro/ma/support/legal/ui/MALegalDetailsViewModel$LegalDetailsState$ContentRetrieved;", "Lcom/disney/wdpro/ma/support/legal/ui/MALegalDetailsViewModel$LegalDetailsState$LegalError;", "ma-legal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class LegalDetailsState {

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/support/legal/ui/MALegalDetailsViewModel$LegalDetailsState$ContentRetrieved;", "Lcom/disney/wdpro/ma/support/legal/ui/MALegalDetailsViewModel$LegalDetailsState;", "screenTitle", "", "modelsList", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getScreenTitle", "()Ljava/lang/String;", "getModelsList", "()Ljava/util/List;", "ma-legal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ContentRetrieved extends LegalDetailsState {

            @NotNull
            private final List<MADiffUtilAdapterItem> modelsList;

            @Nullable
            private final String screenTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ContentRetrieved(@Nullable String str, @NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "modelsList");
                this.screenTitle = str;
                this.modelsList = list;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getModelsList() {
                return this.modelsList;
            }

            @Nullable
            public final String getScreenTitle() {
                return this.screenTitle;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/legal/ui/MALegalDetailsViewModel$LegalDetailsState$LegalError;", "Lcom/disney/wdpro/ma/support/legal/ui/MALegalDetailsViewModel$LegalDetailsState;", "<init>", "()V", "ma-legal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class LegalError extends LegalDetailsState {

            @NotNull
            public static final LegalError INSTANCE = new LegalError();

            private LegalError() {
                super(null);
            }
        }

        public /* synthetic */ LegalDetailsState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private LegalDetailsState() {
        }
    }

    @Inject
    public MALegalDetailsViewModel(@NotNull MALegalDetailsViewItemsFactory mALegalDetailsViewItemsFactory, @NotNull MAScreenContentRepository<MALegalDetailsScreenContent> mAScreenContentRepository) {
        Intrinsics.checkNotNullParameter(mALegalDetailsViewItemsFactory, "viewItemsFactory");
        Intrinsics.checkNotNullParameter(mAScreenContentRepository, "screenContentRepository");
        this.viewItemsFactory = mALegalDetailsViewItemsFactory;
        this.screenContentRepository = mAScreenContentRepository;
        this._screenState = new r0<>();
    }

    @NotNull
    public final m0<LegalDetailsState> getScreenState() {
        return this._screenState;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void initialize() throws NoWhenBranchMatchedException {
        Object contentRetrieved;
        Result.Success screenContent = this.screenContentRepository.getScreenContent();
        if (screenContent instanceof Result.Success) {
            Result.Success success = screenContent;
            contentRetrieved = new LegalDetailsState.ContentRetrieved(((MALegalDetailsScreenContent) success.getData()).getScreenTitle().getText(), this.viewItemsFactory.createViewState(((MALegalDetailsScreenContent) success.getData()).getLegalDetailItems()));
        } else {
            if (!(screenContent instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            contentRetrieved = LegalDetailsState.LegalError.INSTANCE;
        }
        this._screenState.setValue(contentRetrieved);
    }
}

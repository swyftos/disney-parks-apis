package com.disney.wdpro.dine.mvvm.modify.party;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextSwitcher;
import com.disney.wdpro.dine.mvvm.common.view.DineFoundationActivity;
import com.disney.wdpro.dine.mvvm.common.view.ext.ActivityExtensionsKt;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.util.DineItineraryCacheUtilKt;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.support.widget.SnowballHeader;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/party/UpdatePartyActivity;", "Lcom/disney/wdpro/dine/mvvm/common/view/DineFoundationActivity;", "<init>", "()V", "diningItem", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "getLayoutResourceId", "", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UpdatePartyActivity extends DineFoundationActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String EXTRA_DINING_ASSET = "DiningAsset";

    @NotNull
    private static final String EXTRA_DINING_ITEM = "DiningItem";
    private DiningItem diningItem;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/party/UpdatePartyActivity$Companion;", "", "<init>", "()V", "EXTRA_DINING_ITEM", "", "EXTRA_DINING_ASSET", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "diningItem", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull DiningItem diningItem) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(diningItem, "diningItem");
            Intent intent = new Intent(context, (Class<?>) UpdatePartyActivity.class);
            intent.putExtra(UpdatePartyActivity.EXTRA_DINING_ITEM, (Serializable) diningItem);
            intent.putExtra(UpdatePartyActivity.EXTRA_DINING_ASSET, diningItem.getDiningAsset());
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            return intent;
        }

        private Companion() {
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.common.view.DineFoundationActivity
    public int getLayoutResourceId() {
        return R.layout.activity_stack;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.dine.mvvm.common.view.DineFoundationActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        DiningItem serializableExtra = getIntent().getSerializableExtra(EXTRA_DINING_ITEM);
        DiningItem diningItem = null;
        DiningItem diningItem2 = serializableExtra instanceof DiningItem ? serializableExtra : null;
        if (diningItem2 == null) {
            throw new IllegalStateException("Dining item cannot be null");
        }
        this.diningItem = diningItem2;
        String stringExtra = getIntent().getStringExtra(EXTRA_DINING_ASSET);
        DiningItem diningItem3 = this.diningItem;
        if (diningItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diningItem");
            diningItem3 = null;
        }
        this.diningItem = DineItineraryCacheUtilKt.appendDiningAssetInDinningItem(diningItem3, stringExtra);
        super.onCreate(savedInstanceState);
        SnowballHeader snowballHeaderFindViewById = findViewById(R.id.toolbar);
        if (snowballHeaderFindViewById != null) {
            ActivityExtensionsKt.linkHeaderViewModel(this, getHeaderViewModelFactory(), snowballHeaderFindViewById);
            TextSwitcher headerViewTitle = snowballHeaderFindViewById.getHeaderViewTitle();
            if (headerViewTitle != null) {
                headerViewTitle.setMeasureAllChildren(false);
            }
        }
        if (savedInstanceState == null) {
            com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
            UpdatePartyFragment.Companion companion = UpdatePartyFragment.INSTANCE;
            DiningItem diningItem4 = this.diningItem;
            if (diningItem4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diningItem");
            } else {
                diningItem = diningItem4;
            }
            cVar.o(companion.createNavigationEntry(diningItem));
        }
    }
}

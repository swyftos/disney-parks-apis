package com.disney.wdpro.eservices_ui.key.domain;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItem;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItemKt;
import com.disney.wdpro.eservices_ui.key.services.DigitalKeyService;
import com.disney.wdpro.eservices_ui.key.ui.activities.BaseUnlockActivity;
import com.disney.wdpro.eservices_ui.key.utils.PreferencesUtils;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.domain.notification.ChangeListener;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.google.common.collect.i3;
import com.google.common.collect.y0;
import java.io.Serializable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B)\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u000e2\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/domain/ResortItemsChangeHandler;", "Lcom/disney/wdpro/itinerary_cache/domain/notification/ChangeListener;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "accessManager", "Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;", "preferencesUtils", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;", "disneyResortItem", "", "ifUSerHasDKAccess", "(Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;)V", "Lcom/google/common/collect/y0;", "addedItems", "onItemsAdded", "(Lcom/google/common/collect/y0;)V", "updatedItems", "onItemsUpdated", "Landroid/content/Context;", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResortItemsChangeHandler implements ChangeListener {

    @NotNull
    private final AccessManager accessManager;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final Context context;

    @NotNull
    private final PreferencesUtils preferencesUtils;

    @Inject
    public ResortItemsChangeHandler(@NotNull Context context, @NotNull AccessManager accessManager, @NotNull PreferencesUtils preferencesUtils, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        Intrinsics.checkNotNullParameter(preferencesUtils, "preferencesUtils");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.context = context;
        this.accessManager = accessManager;
        this.preferencesUtils = preferencesUtils;
        this.authenticationManager = authenticationManager;
    }

    private final void ifUSerHasDKAccess(DisneyResortItem disneyResortItem) {
        try {
            this.context.startService(new Intent(this.context, (Class<?>) DigitalKeyService.class).setAction(DigitalKeyService.ACTION_REGISTER).putExtra(BaseUnlockActivity.EXTRA_RESORT_ITEM, (Serializable) disneyResortItem));
        } catch (IllegalStateException unused) {
        }
    }

    public void onItemsAdded(@NotNull y0<?> addedItems) {
        Intrinsics.checkNotNullParameter(addedItems, "addedItems");
        if (this.preferencesUtils.isUserRegistered(this.authenticationManager.getUserEmail())) {
            return;
        }
        i3 i3VarJ = addedItems.j();
        Intrinsics.checkNotNullExpressionValue(i3VarJ, "iterator(...)");
        while (i3VarJ.hasNext()) {
            Object next = i3VarJ.next();
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.disney.wdpro.service.model.itinerary.ItineraryItem");
            DisneyResortItem disneyResortItem = DisneyResortItemKt.toDisneyResortItem((ItineraryItem) next);
            if (this.accessManager.currentUserHasDigitalKeyAccess(disneyResortItem)) {
                ifUSerHasDKAccess(disneyResortItem);
                break;
            }
        }
        this.accessManager.loadResortConfiguration();
    }

    public void onItemsUpdated(@Nullable y0<?> updatedItems) {
        this.accessManager.loadResortConfiguration();
    }
}

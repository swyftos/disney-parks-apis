package com.disney.wdpro.eservices_ui.olci.ui.adapters.required;

import android.content.Context;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAccessibilityUtils;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0016\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\t0\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredDelegateAdapterFactory;", "", "context", "Landroid/content/Context;", "olciAccessibilityUtils", "Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAccessibilityUtils;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAccessibilityUtils;)V", "createDelegateAdapter", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredDelegateAdapter;", "adapterType", "", "createRequiredDelegateAdapters", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class RequiredDelegateAdapterFactory {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final OlciAccessibilityUtils olciAccessibilityUtils;

    @Inject
    public RequiredDelegateAdapterFactory(@NotNull Context context, @NotNull OlciAccessibilityUtils olciAccessibilityUtils) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(olciAccessibilityUtils, "olciAccessibilityUtils");
        this.context = context;
        this.olciAccessibilityUtils = olciAccessibilityUtils;
    }

    @NotNull
    public RequiredDelegateAdapter<?, ?> createDelegateAdapter(int adapterType) {
        switch (adapterType) {
            case 0:
                return new RequiredIntroAdapter(this.context);
            case 1:
                return new RequiredNotificationsAdapter(this.context);
            case 2:
                return new RequiredArrivalAdapter(this.context);
            case 3:
                return new RequiredCardAdapter(this.context);
            case 4:
                return new RequiredPinsAdapter(this.context);
            case 5:
                return new RequiredAddressAdapter();
            case 6:
                return new RequiredMagicBandsAdapter();
            case 7:
                return new RequiredServiceYourWayAdapter(this.context, this.olciAccessibilityUtils);
            default:
                return new RequiredIntroAdapter(this.context);
        }
    }

    @NotNull
    public List<RequiredDelegateAdapter<?, ?>> createRequiredDelegateAdapters() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(createDelegateAdapter(0));
        arrayList.add(createDelegateAdapter(1));
        arrayList.add(createDelegateAdapter(2));
        arrayList.add(createDelegateAdapter(3));
        arrayList.add(createDelegateAdapter(4));
        arrayList.add(createDelegateAdapter(6));
        arrayList.add(createDelegateAdapter(7));
        arrayList.add(createDelegateAdapter(5));
        return arrayList;
    }
}

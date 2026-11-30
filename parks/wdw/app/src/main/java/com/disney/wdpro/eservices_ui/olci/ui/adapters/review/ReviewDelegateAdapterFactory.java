package com.disney.wdpro.eservices_ui.olci.ui.adapters.review;

import android.content.Context;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.AdapterKeys;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0016\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00070\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewDelegateAdapterFactory;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "createDelegateAdapter", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewDelegateAdapter;", "adapterType", "", "createReviewDelegateAdapters", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ReviewDelegateAdapterFactory {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @Inject
    public ReviewDelegateAdapterFactory(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    public ReviewDelegateAdapter<?, ?> createDelegateAdapter(int adapterType) {
        switch (adapterType) {
            case 0:
                return new ReviewIntroAdapter();
            case 1:
                return new ReviewNotificationsAdapter(this.context);
            case 2:
                return new ReviewArrivalAdapter(this.context);
            case 3:
                return new ReviewCardAdapter(this.context);
            case 4:
                return new ReviewPinsAdapter(this.context);
            case 5:
                return new ReviewRequestsAdapter(this.context);
            case 6:
                return new ReviewAddressAdapter();
            case 7:
                return new ReviewTermsAdapter();
            case 8:
                return new ReviewMagicBandsAdapter();
            case AdapterKeys.KEY_REVIEW_SERVICE_YOUR_WAY /* 9 */:
                return new ReviewServiceYourWayAdapter(this.context);
            case 10:
                return new ReviewPetPolicyAdapter();
            default:
                return new ReviewIntroAdapter();
        }
    }

    @NotNull
    public List<ReviewDelegateAdapter<?, ?>> createReviewDelegateAdapters() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(createDelegateAdapter(0));
        arrayList.add(createDelegateAdapter(1));
        arrayList.add(createDelegateAdapter(2));
        arrayList.add(createDelegateAdapter(3));
        arrayList.add(createDelegateAdapter(4));
        arrayList.add(createDelegateAdapter(9));
        arrayList.add(createDelegateAdapter(5));
        arrayList.add(createDelegateAdapter(8));
        arrayList.add(createDelegateAdapter(6));
        arrayList.add(createDelegateAdapter(10));
        arrayList.add(createDelegateAdapter(7));
        return arrayList;
    }
}

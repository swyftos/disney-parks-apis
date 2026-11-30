package com.disney.cruise.disneycruise.feature.futurecruise.ui;

import com.disney.cruise.disneycruise.adapters.ViewType;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseSection;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import com.go.disney.disneycruise.widget.adapter.delegate.HowDoesItWorkCtaDelegate;
import com.go.disney.disneycruise.widget.adapter.delegate.HowDoesItWorkHeaderDelegate;
import com.go.disney.disneycruise.widget.adapter.delegate.HowDoesItWorkItemDelegate;
import com.go.disney.disneycruise.widget.adapter.delegate.model.HowDoesItWorkCtaSectionItem;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class HowDoesItWorkAdapter extends MultiViewTypeAdapter implements HowDoesItWorkCtaDelegate.HowDoesItWorkCtaListener {
    private List<FutureCruiseSection> futureCruiseHowDoesItWork;
    private OnInteractionListener listener;

    public interface OnInteractionListener {
        void onHowDoesItWorkCtaClicked();
    }

    public HowDoesItWorkAdapter(OnInteractionListener listener) {
        this.listener = listener;
        putDelegate(ViewType.HOW_DOES_IT_WORK_HEADER.ordinal(), new HowDoesItWorkHeaderDelegate());
        putDelegate(ViewType.HOW_DOES_IT_WORK_INFO_ITEM.ordinal(), new HowDoesItWorkItemDelegate());
        putDelegate(ViewType.HOW_DOES_IT_WORK_CTA.ordinal(), new HowDoesItWorkCtaDelegate(this));
    }

    private void addAdapterInfo() {
        if (this.futureCruiseHowDoesItWork != null) {
            clearItemList();
            for (FutureCruiseSection futureCruiseSection : this.futureCruiseHowDoesItWork) {
                String code = futureCruiseSection.getCode();
                code.getClass();
                switch (code) {
                    case "0000008":
                        addItem(ViewType.HOW_DOES_IT_WORK_HEADER.ordinal(), futureCruiseSection.getValue());
                        break;
                    case "0000019":
                        if (((HowDoesItWorkCtaSectionItem) futureCruiseSection.getValue()).isShouldShowCta()) {
                            addItem(ViewType.HOW_DOES_IT_WORK_CTA.ordinal(), futureCruiseSection.getValue());
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "0000021":
                        addItem(ViewType.HOW_DOES_IT_WORK_INFO_ITEM.ordinal(), futureCruiseSection.getValue());
                        break;
                }
            }
        }
    }

    public void setHowDoesItWorkInfo(List<FutureCruiseSection> futureCruiseHowDoesItWork) {
        this.futureCruiseHowDoesItWork = futureCruiseHowDoesItWork;
        addAdapterInfo();
    }

    @Override // com.go.disney.disneycruise.widget.adapter.delegate.HowDoesItWorkCtaDelegate.HowDoesItWorkCtaListener
    public void onHowDoesItWorkCtaClicked() {
        this.listener.onHowDoesItWorkCtaClicked();
    }
}

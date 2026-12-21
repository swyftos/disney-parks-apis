package com.go.disney.disneycruise.athome.model;

import android.media.Image;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.widget.CarouselPage;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: SingleCardItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010(\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001c\u0010/\u001a\u0004\u0018\u000100X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/go/disney/disneycruise/athome/model/SingleCardItem;", "", "<init>", "()V", "image", "", "getImage", "()Ljava/lang/String;", "setImage", "(Ljava/lang/String;)V", "title", "getTitle", "setTitle", "description", "getDescription", "setDescription", "linkTitle", "getLinkTitle", "setLinkTitle", "linkURL", "getLinkURL", "setLinkURL", "placeholder", "Landroid/media/Image;", "getPlaceholder", "()Landroid/media/Image;", "setPlaceholder", "(Landroid/media/Image;)V", "imageAltText", "getImageAltText", "setImageAltText", "trackAction", "getTrackAction", "setTrackAction", "showConfirmationDialog", "", "getShowConfirmationDialog", "()Z", "setShowConfirmationDialog", "(Z)V", "carouselList", "", "Lcom/go/disney/disneycruise/widget/CarouselPage;", "getCarouselList", "()Ljava/util/List;", "setCarouselList", "(Ljava/util/List;)V", Constants.CARD_TYPE, "Lcom/go/disney/disneycruise/athome/model/SingleCardType;", "getCardType", "()Lcom/go/disney/disneycruise/athome/model/SingleCardType;", "setCardType", "(Lcom/go/disney/disneycruise/athome/model/SingleCardType;)V", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class SingleCardItem {
    public static final int $stable = 8;
    private SingleCardType cardType;
    private List<CarouselPage> carouselList;
    private String description;
    private String image;
    private String imageAltText;
    private String linkTitle;
    private String linkURL;
    private Image placeholder;
    private boolean showConfirmationDialog;
    private String title;
    private String trackAction;

    public final String getImage() {
        return this.image;
    }

    public final void setImage(String str) {
        this.image = str;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final String getDescription() {
        return this.description;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final String getLinkTitle() {
        return this.linkTitle;
    }

    public final void setLinkTitle(String str) {
        this.linkTitle = str;
    }

    public final String getLinkURL() {
        return this.linkURL;
    }

    public final void setLinkURL(String str) {
        this.linkURL = str;
    }

    public final Image getPlaceholder() {
        return this.placeholder;
    }

    public final void setPlaceholder(Image image) {
        this.placeholder = image;
    }

    public final String getImageAltText() {
        return this.imageAltText;
    }

    public final void setImageAltText(String str) {
        this.imageAltText = str;
    }

    public final String getTrackAction() {
        return this.trackAction;
    }

    public final void setTrackAction(String str) {
        this.trackAction = str;
    }

    public final boolean getShowConfirmationDialog() {
        return this.showConfirmationDialog;
    }

    public final void setShowConfirmationDialog(boolean z) {
        this.showConfirmationDialog = z;
    }

    public final List<CarouselPage> getCarouselList() {
        return this.carouselList;
    }

    public final void setCarouselList(List<CarouselPage> list) {
        this.carouselList = list;
    }

    public final SingleCardType getCardType() {
        return this.cardType;
    }

    public final void setCardType(SingleCardType singleCardType) {
        this.cardType = singleCardType;
    }
}

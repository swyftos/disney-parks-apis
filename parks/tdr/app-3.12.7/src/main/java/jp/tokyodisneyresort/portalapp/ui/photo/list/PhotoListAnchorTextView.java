package jp.tokyodisneyresort.portalapp.ui.photo.list;

import R9.PhotoItem;
import R9.R0;
import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$string;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: PhotoListAnchorTextView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ;\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016R*\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR*\u0010\r\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R6\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R6\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)¨\u0006-"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/list/PhotoListAnchorTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "photoSelectMode", "LR9/R0;", "photoListType", "", "LR9/M;", "photos", "selectedPhotos", "Lza/G;", "s", "(ZLR9/R0;Ljava/util/List;Ljava/util/List;)V", "r", "()V", "value", "h", "Z", "getPhotoSelectMode", "()Z", "setPhotoSelectMode", "(Z)V", "i", "LR9/R0;", "getPhotoListType", "()LR9/R0;", "setPhotoListType", "(LR9/R0;)V", "j", "Ljava/util/List;", "getPhotos", "()Ljava/util/List;", "setPhotos", "(Ljava/util/List;)V", "k", "getSelectedPhotos", "setSelectedPhotos", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhotoListAnchorTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean photoSelectMode;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private R0 photoListType;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private List<PhotoItem> photos;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private List<PhotoItem> selectedPhotos;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PhotoListAnchorTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x007e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0082  */
    /* JADX WARN: Code duplicated, block: B:47:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0095  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bd  */
    private final void s(boolean photoSelectMode, R0 photoListType, List<PhotoItem> photos, List<PhotoItem> selectedPhotos) {
        R0 r10;
        String string;
        R0 r11 = R0.PURCHASE;
        if (photoListType == r11 && photoSelectMode) {
            if (photos == null || !photos.isEmpty()) {
                Iterator<T> it = photos.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((PhotoItem) it.next()).z()) {
                            if (photoSelectMode) {
                            }
                            setEnabled(z);
                            if (!photoSelectMode) {
                                if (photoSelectMode) {
                                    r10 = R0.PURCHASE;
                                    if (photoListType != r10) {
                                        if (photoListType == r10) {
                                            string = getContext().getString(R$string.format_photo_list_next, Integer.valueOf(selectedPhotos.size()));
                                        } else if (selectedPhotos.isEmpty()) {
                                            string = getContext().getString(R$string.label_photo_list_save);
                                        } else {
                                            string = getContext().getString(R$string.format_photo_list_save, Integer.valueOf(selectedPhotos.size()));
                                        }
                                    } else if (photoListType == r10) {
                                        string = getContext().getString(R$string.format_photo_list_next, Integer.valueOf(selectedPhotos.size()));
                                    } else if (selectedPhotos.isEmpty()) {
                                        string = getContext().getString(R$string.label_photo_list_save);
                                    } else {
                                        string = getContext().getString(R$string.format_photo_list_save, Integer.valueOf(selectedPhotos.size()));
                                    }
                                } else {
                                    string = getContext().getString(R$string.label_photo_list_download_select);
                                }
                            } else if (photoSelectMode) {
                                string = getContext().getString(R$string.label_photo_list_download_select);
                            } else {
                                r10 = R0.PURCHASE;
                                if (photoListType != r10) {
                                    if (photoListType == r10) {
                                        string = getContext().getString(R$string.format_photo_list_next, Integer.valueOf(selectedPhotos.size()));
                                    } else if (selectedPhotos.isEmpty()) {
                                        string = getContext().getString(R$string.label_photo_list_save);
                                    } else {
                                        string = getContext().getString(R$string.format_photo_list_save, Integer.valueOf(selectedPhotos.size()));
                                    }
                                } else if (photoListType == r10) {
                                    string = getContext().getString(R$string.format_photo_list_next, Integer.valueOf(selectedPhotos.size()));
                                } else if (selectedPhotos.isEmpty()) {
                                    string = getContext().getString(R$string.label_photo_list_save);
                                } else {
                                    string = getContext().getString(R$string.format_photo_list_save, Integer.valueOf(selectedPhotos.size()));
                                }
                            }
                            setText(string);
                        }
                    }
                }
            }
        } else {
            if (photoListType != r11) {
                if (photoListType == R0.DOWNLOAD && !photos.isEmpty()) {
                    if (photoSelectMode) {
                    }
                }
                setEnabled(z);
                if (!photoSelectMode) {
                    if (photoSelectMode) {
                        string = getContext().getString(R$string.label_photo_list_download_select);
                    } else {
                        r10 = R0.PURCHASE;
                        if (photoListType != r10) {
                            if (photoListType == r10) {
                                string = getContext().getString(R$string.format_photo_list_next, Integer.valueOf(selectedPhotos.size()));
                            } else if (selectedPhotos.isEmpty()) {
                                string = getContext().getString(R$string.label_photo_list_save);
                            } else {
                                string = getContext().getString(R$string.format_photo_list_save, Integer.valueOf(selectedPhotos.size()));
                            }
                        } else if (photoListType == r10) {
                            string = getContext().getString(R$string.format_photo_list_next, Integer.valueOf(selectedPhotos.size()));
                        } else if (selectedPhotos.isEmpty()) {
                            string = getContext().getString(R$string.label_photo_list_save);
                        } else {
                            string = getContext().getString(R$string.format_photo_list_save, Integer.valueOf(selectedPhotos.size()));
                        }
                    }
                } else if (photoSelectMode) {
                    string = getContext().getString(R$string.label_photo_list_download_select);
                } else {
                    r10 = R0.PURCHASE;
                    if (photoListType != r10) {
                        if (photoListType == r10) {
                            string = getContext().getString(R$string.format_photo_list_next, Integer.valueOf(selectedPhotos.size()));
                        } else if (selectedPhotos.isEmpty()) {
                            string = getContext().getString(R$string.label_photo_list_save);
                        } else {
                            string = getContext().getString(R$string.format_photo_list_save, Integer.valueOf(selectedPhotos.size()));
                        }
                    } else if (photoListType == r10) {
                        string = getContext().getString(R$string.format_photo_list_next, Integer.valueOf(selectedPhotos.size()));
                    } else if (selectedPhotos.isEmpty()) {
                        string = getContext().getString(R$string.label_photo_list_save);
                    } else {
                        string = getContext().getString(R$string.format_photo_list_save, Integer.valueOf(selectedPhotos.size()));
                    }
                }
                setText(string);
            }
            if (photos == null || !photos.isEmpty()) {
                Iterator<T> it2 = photos.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (!((PhotoItem) it2.next()).A()) {
                            boolean z10 = photoSelectMode || !selectedPhotos.isEmpty();
                            setEnabled(z10);
                            if (!photoSelectMode && photoListType == R0.PURCHASE) {
                                string = getContext().getString(R$string.label_photo_list_buy_select);
                            } else if (photoSelectMode) {
                                string = getContext().getString(R$string.label_photo_list_download_select);
                            } else {
                                r10 = R0.PURCHASE;
                                if (photoListType != r10 && selectedPhotos.isEmpty()) {
                                    string = getContext().getString(R$string.label_photo_list_next);
                                } else if (photoListType == r10) {
                                    string = getContext().getString(R$string.format_photo_list_next, Integer.valueOf(selectedPhotos.size()));
                                } else if (selectedPhotos.isEmpty()) {
                                    string = getContext().getString(R$string.label_photo_list_save);
                                } else {
                                    string = getContext().getString(R$string.format_photo_list_save, Integer.valueOf(selectedPhotos.size()));
                                }
                            }
                            setText(string);
                        }
                    }
                }
            }
        }
        setEnabled(z10);
        if (!photoSelectMode) {
            if (photoSelectMode) {
                string = getContext().getString(R$string.label_photo_list_download_select);
            } else {
                r10 = R0.PURCHASE;
                if (photoListType != r10) {
                    if (photoListType == r10) {
                        string = getContext().getString(R$string.format_photo_list_next, Integer.valueOf(selectedPhotos.size()));
                    } else if (selectedPhotos.isEmpty()) {
                        string = getContext().getString(R$string.label_photo_list_save);
                    } else {
                        string = getContext().getString(R$string.format_photo_list_save, Integer.valueOf(selectedPhotos.size()));
                    }
                } else if (photoListType == r10) {
                    string = getContext().getString(R$string.format_photo_list_next, Integer.valueOf(selectedPhotos.size()));
                } else if (selectedPhotos.isEmpty()) {
                    string = getContext().getString(R$string.label_photo_list_save);
                } else {
                    string = getContext().getString(R$string.format_photo_list_save, Integer.valueOf(selectedPhotos.size()));
                }
            }
        } else if (photoSelectMode) {
            string = getContext().getString(R$string.label_photo_list_download_select);
        } else {
            r10 = R0.PURCHASE;
            if (photoListType != r10) {
                if (photoListType == r10) {
                    string = getContext().getString(R$string.format_photo_list_next, Integer.valueOf(selectedPhotos.size()));
                } else if (selectedPhotos.isEmpty()) {
                    string = getContext().getString(R$string.label_photo_list_save);
                } else {
                    string = getContext().getString(R$string.format_photo_list_save, Integer.valueOf(selectedPhotos.size()));
                }
            } else if (photoListType == r10) {
                string = getContext().getString(R$string.format_photo_list_next, Integer.valueOf(selectedPhotos.size()));
            } else if (selectedPhotos.isEmpty()) {
                string = getContext().getString(R$string.label_photo_list_save);
            } else {
                string = getContext().getString(R$string.format_photo_list_save, Integer.valueOf(selectedPhotos.size()));
            }
        }
        setText(string);
    }

    public final R0 getPhotoListType() {
        return this.photoListType;
    }

    public final boolean getPhotoSelectMode() {
        return this.photoSelectMode;
    }

    public final List<PhotoItem> getPhotos() {
        return this.photos;
    }

    public final List<PhotoItem> getSelectedPhotos() {
        return this.selectedPhotos;
    }

    public final void r() {
        s(this.photoSelectMode, this.photoListType, this.photos, this.selectedPhotos);
    }

    public final void setPhotoListType(R0 value) {
        C4448t.f(value, "value");
        this.photoListType = value;
        s(this.photoSelectMode, value, this.photos, this.selectedPhotos);
    }

    public final void setPhotoSelectMode(boolean z10) {
        this.photoSelectMode = z10;
        s(z10, this.photoListType, this.photos, this.selectedPhotos);
    }

    public final void setPhotos(List<PhotoItem> value) {
        C4448t.f(value, "value");
        this.photos = value;
        s(this.photoSelectMode, this.photoListType, value, this.selectedPhotos);
    }

    public final void setSelectedPhotos(List<PhotoItem> value) {
        C4448t.f(value, "value");
        this.selectedPhotos = value;
        s(this.photoSelectMode, this.photoListType, this.photos, value);
    }

    public /* synthetic */ PhotoListAnchorTextView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoListAnchorTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.photoListType = R0.PURCHASE;
        this.photos = C4423q.k();
        this.selectedPhotos = C4423q.k();
    }
}

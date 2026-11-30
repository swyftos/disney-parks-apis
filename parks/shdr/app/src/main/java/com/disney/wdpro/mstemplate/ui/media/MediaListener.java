package com.disney.wdpro.mstemplate.ui.media;

import com.disney.wdpro.mstemplate.bean.MediaData;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/mstemplate/ui/media/MediaListener;", "", "onMediaBack", "", "mediaData", "", "Lcom/disney/wdpro/mstemplate/bean/MediaData;", "onItemChange", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface MediaListener {
    void onItemChange(int position);

    void onMediaBack(List<MediaData> mediaData);
}

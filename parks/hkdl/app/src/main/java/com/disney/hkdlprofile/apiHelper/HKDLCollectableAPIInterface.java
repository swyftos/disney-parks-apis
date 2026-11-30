package com.disney.hkdlprofile.apiHelper;

import com.disney.hkdlprofile.model.Collectable;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/hkdlprofile/apiHelper/HKDLCollectableAPIInterface;", "", "onSuccess", "", "collectables", "", "Lcom/disney/hkdlprofile/model/Collectable;", "onFailure", "message", "", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface HKDLCollectableAPIInterface {
    void onFailure(String message);

    void onSuccess(List<Collectable> collectables);
}

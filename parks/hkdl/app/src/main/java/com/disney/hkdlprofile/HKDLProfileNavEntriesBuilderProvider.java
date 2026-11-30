package com.disney.hkdlprofile;

import android.content.Context;
import com.disney.wdpro.aligator.NavigationEntry;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/hkdlprofile/HKDLProfileNavEntriesBuilderProvider;", "", "getHKDLProfileWebServicesNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "activity", "Landroid/content/Context;", "entryPt", "", "lightBoxNavigationEntry", "Lcom/disney/hkdlprofile/LightBoxNavigationEntry;", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface HKDLProfileNavEntriesBuilderProvider {
    NavigationEntry<?> getHKDLProfileWebServicesNavigationEntry(Context activity, String entryPt, LightBoxNavigationEntry lightBoxNavigationEntry);
}

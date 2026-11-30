package com.disney.wdpro.tangram_ui.di;

import com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment;
import com.disney.wdpro.tangram_ui.mycenter.MyCenterBottomViewCellWrapper;
import com.disney.wdpro.tangram_ui.mycenter.aboutRules.AboutRulesHeaderCell;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/tangram_ui/di/TangramUIComponent;", "", "inject", "", "fragment", "Lcom/disney/wdpro/tangram_ui/fragment/BaseDynamicFragment;", "myCenterBottomViewCellWrapper", "Lcom/disney/wdpro/tangram_ui/mycenter/MyCenterBottomViewCellWrapper;", "aboutRulesHeaderCell", "Lcom/disney/wdpro/tangram_ui/mycenter/aboutRules/AboutRulesHeaderCell;", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface TangramUIComponent {
    void inject(BaseDynamicFragment fragment);

    void inject(MyCenterBottomViewCellWrapper myCenterBottomViewCellWrapper);

    void inject(AboutRulesHeaderCell aboutRulesHeaderCell);
}

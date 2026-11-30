package com.disney.wdpro.tangram.core.service.imp;

import com.disney.wdpro.tangram.config.model.PageBean;
import com.disney.wdpro.tangram.core.service.PageOwner;
import com.disney.wdpro.tangram.core.service.SimplePageInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/tangram/core/service/imp/PageOwnerImp;", "Lcom/disney/wdpro/tangram/core/service/PageOwner;", "category", "", "<init>", "(Ljava/lang/String;)V", "currentPageInfo", "Lcom/disney/wdpro/tangram/core/service/SimplePageInfo;", "getCurrentPageInfo", "()Lcom/disney/wdpro/tangram/core/service/SimplePageInfo;", "themeId", "getThemeId", "()Ljava/lang/String;", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PageOwnerImp implements PageOwner {
    private final SimplePageInfo currentPageInfo;

    public PageOwnerImp(String category) {
        Intrinsics.checkNotNullParameter(category, "category");
        SimplePageInfo.Companion companion = SimplePageInfo.INSTANCE;
        PageBean pageBean = DefaultPageManager.INSTANCE.getPageBean(category);
        this.currentPageInfo = companion.initByPageBean(pageBean == null ? new PageBean() : pageBean);
    }

    @Override // com.disney.wdpro.tangram.core.service.PageOwner
    public SimplePageInfo getCurrentPageInfo() {
        return this.currentPageInfo;
    }

    @Override // com.disney.wdpro.tangram.core.service.PageOwner
    public String getThemeId() {
        return getCurrentPageInfo().getThemeId();
    }
}

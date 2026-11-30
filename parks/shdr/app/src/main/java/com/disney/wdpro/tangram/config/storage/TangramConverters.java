package com.disney.wdpro.tangram.config.storage;

import com.disney.wdpro.tangram.config.model.PageBean;
import com.disney.wdpro.tangram.config.model.RemoteDataSourceBean;
import com.disney.wdpro.tangram.config.model.StyleScheme;
import com.disney.wdpro.tangram.config.model.TabBean;
import com.disney.wdpro.tangram.util.TangramUtils;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0014\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007J\u0014\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u000bH\u0007J\u0014\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007J\u0014\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u000eH\u0007J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007J\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0011H\u0007J\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/tangram/config/storage/TangramConverters;", "", "<init>", "()V", "dataSourceToStr", "", "data", "Lcom/disney/wdpro/tangram/config/model/RemoteDataSourceBean;", "strToDataSource", "str", "pageBeanToStr", "Lcom/disney/wdpro/tangram/config/model/PageBean;", "strToPageBean", "styleSchemeToStr", "Lcom/disney/wdpro/tangram/config/model/StyleScheme;", "strToStyleScheme", "tabBeanToStr", "Lcom/disney/wdpro/tangram/config/model/TabBean;", "strToTabBean", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TangramConverters {
    public final String dataSourceToStr(RemoteDataSourceBean data) {
        if (data == null) {
            return null;
        }
        return TangramUtils.gson.toJson(data);
    }

    public final String pageBeanToStr(PageBean data) {
        if (data == null) {
            return null;
        }
        return TangramUtils.gson.toJson(data);
    }

    public final RemoteDataSourceBean strToDataSource(String str) {
        if (str == null) {
            return null;
        }
        return (RemoteDataSourceBean) TangramUtils.gson.fromJson(str, RemoteDataSourceBean.class);
    }

    public final PageBean strToPageBean(String str) {
        if (str == null) {
            return null;
        }
        return (PageBean) TangramUtils.gson.fromJson(str, PageBean.class);
    }

    public final StyleScheme strToStyleScheme(String str) {
        if (str == null) {
            return null;
        }
        return (StyleScheme) TangramUtils.gson.fromJson(str, StyleScheme.class);
    }

    public final TabBean strToTabBean(String str) {
        if (str == null) {
            return null;
        }
        return (TabBean) TangramUtils.gson.fromJson(str, TabBean.class);
    }

    public final String styleSchemeToStr(StyleScheme data) {
        if (data == null) {
            return null;
        }
        return TangramUtils.gson.toJson(data);
    }

    public final String tabBeanToStr(TabBean data) {
        if (data == null) {
            return null;
        }
        return TangramUtils.gson.toJson(data);
    }
}

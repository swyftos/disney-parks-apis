package com.disney.wdpro.park.deeplink;

import android.net.Uri;
import com.disney.wdpro.support.bottombar.q0;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
public class y {
    private final List<u> parkLocations;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$park$deeplink$FinderDeepLinkHandler$DeepLinkPaths;

        static {
            int[] iArr = new int[b.values().length];
            $SwitchMap$com$disney$wdpro$park$deeplink$FinderDeepLinkHandler$DeepLinkPaths = iArr;
            try {
                iArr[b.DASHBOARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$park$deeplink$FinderDeepLinkHandler$DeepLinkPaths[b.FINDER_PATH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$park$deeplink$FinderDeepLinkHandler$DeepLinkPaths[b.HOME_PATH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$park$deeplink$FinderDeepLinkHandler$DeepLinkPaths[b.MORE_SCREEN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$park$deeplink$FinderDeepLinkHandler$DeepLinkPaths[b.SEARCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    enum b {
        DASHBOARD("homescreen"),
        FINDER_PATH(q0.TAB_TYPE_FINDER),
        HOME_PATH(q0.TAB_TYPE_HOME),
        MORE_SCREEN("menu"),
        SEARCH("search");

        private String path;

        b(String str) {
            this.path = str;
        }

        public static b getDeepLinkByPath(String str) {
            for (b bVar : values()) {
                if (bVar.getPath().equals(str)) {
                    return bVar;
                }
            }
            return HOME_PATH;
        }

        public String getPath() {
            return this.path;
        }
    }

    @Inject
    public y(List<u> list) {
        this.parkLocations = list;
    }

    private String a(String str) {
        for (u uVar : this.parkLocations) {
            if (uVar.getLocationName().equals(str)) {
                return uVar.getFacilityId();
            }
        }
        return null;
    }

    private void c(x xVar, String str, String str2, String str3, List<String> list, List<String> list2) {
        if (str3 != null) {
            xVar.t(a(str), str2.equals("list"), str3, list, list2);
        }
    }

    private void d(x xVar, Uri uri) {
        String queryParameter = uri.getQueryParameter("location");
        String queryParameter2 = uri.getQueryParameter("filter-names");
        String queryParameter3 = uri.getQueryParameter("filter-ids");
        String queryParameter4 = uri.getQueryParameterNames().contains("resultStyle") ? uri.getQueryParameter("resultStyle") : "";
        List<String> listAsList = Collections.EMPTY_LIST;
        List<String> listAsList2 = queryParameter2 != null ? Arrays.asList(queryParameter2.split(",")) : listAsList;
        if (queryParameter3 != null) {
            listAsList = Arrays.asList(queryParameter3.split(","));
        }
        c(xVar, queryParameter, queryParameter4, uri.getQueryParameter("section"), listAsList2, listAsList);
    }

    private void e(x xVar, Uri uri) {
        xVar.s(uri.getQueryParameter("term"));
    }

    public void b(x xVar, Uri uri) {
        int i = a.$SwitchMap$com$disney$wdpro$park$deeplink$FinderDeepLinkHandler$DeepLinkPaths[b.getDeepLinkByPath(uri.getHost()).ordinal()];
        if (i == 1) {
            xVar.m();
            return;
        }
        if (i == 2) {
            if (b.HOME_PATH.path.equals(uri.getLastPathSegment())) {
                d(xVar, uri);
                return;
            }
            return;
        }
        if (i == 3) {
            d(xVar, uri);
        } else if (i == 4) {
            xVar.F();
        } else {
            if (i != 5) {
                return;
            }
            e(xVar, uri);
        }
    }
}

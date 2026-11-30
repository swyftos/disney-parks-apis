package s40;

import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.service.business.APIConstants;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Ls40/a;", "", "Ljava/util/Date;", APIConstants.UrlParams.DATE, "", "Lcom/disney/wdpro/facility/model/Schedule;", "a", "(Ljava/util/Date;)Ljava/util/List;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {
    List<Schedule> a(Date date);
}

package com.kqds.module.report.dal.mysql.goview;

import com.kqds.framework.common.pojo.PageParam;
import com.kqds.framework.common.pojo.PageResult;
import com.kqds.framework.mybatis.core.mapper.BaseMapperX;
import com.kqds.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.kqds.module.report.dal.dataobject.goview.GoViewProjectDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface GoViewProjectMapper extends BaseMapperX<GoViewProjectDO> {

    default PageResult<GoViewProjectDO> selectPage(PageParam reqVO, Long userId) {
        return selectPage(reqVO, new LambdaQueryWrapperX<GoViewProjectDO>()
                .eq(GoViewProjectDO::getCreator, userId)
                .orderByDesc(GoViewProjectDO::getId));
    }

}

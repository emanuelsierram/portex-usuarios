package com.portex.usuarios.infraestructura.adaptador.repositorio.usuario;

import com.portex.usuarios.infraestructura.jbdc.CustomNamedParameterJdbcTemplate;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class RepositorioUsuarioMysqlTest {

    @Test
    void desactivarActualizaBanderaDesabilitado() {
        NamedParameterJdbcTemplate namedJdbc = mock(NamedParameterJdbcTemplate.class);
        CustomNamedParameterJdbcTemplate jdbc = mock(CustomNamedParameterJdbcTemplate.class);
        when(jdbc.getNamedParameterJdbcTemplate()).thenReturn(namedJdbc);
        RepositorioUsuarioMysql repositorio = new RepositorioUsuarioMysql(jdbc);

        repositorio.desactivar("usuario-1");

        ArgumentCaptor<String> sqlCaptor = ArgumentCaptor.forClass(String.class);
        ArgumentCaptor<MapSqlParameterSource> parametrosCaptor =
                ArgumentCaptor.forClass(MapSqlParameterSource.class);
        verify(namedJdbc).update(sqlCaptor.capture(), parametrosCaptor.capture());
        assertTrue(sqlCaptor.getValue().contains("SET desabilitado = 1"));
        assertEquals("usuario-1", parametrosCaptor.getValue().getValue("usuario"));
    }
}

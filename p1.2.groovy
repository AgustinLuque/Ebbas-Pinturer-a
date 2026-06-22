ACCION Logistica ES
Ambiente
respuesta:booleano //0=no 1=si
cont_est,n_envio,binario,c_base,c_final:entero
prom_est,m_total,peso:real
tipo_envio:alfanumerico 
priori_envio:alfanumerico

//costo base se calcula según el tipo de envío, multiplicado el peso del paquete por: Provincial: $9000 por kg. Nacional:$1.800 por kg.
//sobre el costo base se aplica un recargo según la prioridad:Economica:3%, estándar 8%-
Funcion Dec_a_Bin(n:entero):entero ES
    Ambiente
        multi,bin,valor:=entero
    Proceso
        bandera:=true
        multi:=1
        Si n = 0 entonces
            Dec_a_Bin:=0 
        Sino
            Mientras n=0 hacer
                valor:=n mod2
                bin:=num+valor*multi
                Si valor <> 0 entonces
                    n:=valor
                    multi:=multi*10
                Fin_Si
                n:= n div 2
            Fin_Mientras
            Dec_a_Bin:=bin
        Fin_Si
Fin_Funcion

Proceso
r:=true
cont_est,m_total,n_envio:=0
Mientras r=true hacer

    c_base,c_final:=0
    Escribir('Quiere realizar un envio? Marque 0-no 1-si')
    Leer(respuesta)
    Si respuesta = 1 entonces
        n_envio:=n_envio+1
        Escribir('Que tipo de envio es: "provincial" o "nacional"')
        Leer(tipo_envio)
        Escribir('Ingrese el peso del paquete:')
        Leer(peso)
        Si tipo_envio = "provincial" entonces
            c_base:=peso*900
        Sino
            c_base:=peso*1800
        Fin_Si

        Escribir('Tipo de envio 0-economico 1-estandar')
        Leer(priori_envio)
        Si priori_envio = "economico" entonces
            c_base:= peso*1.03
        Sino
            c_base:= peso*1.08
            cont_est:=cont_est+1
            prom_est:= prom_est+c_base
        Sino
            ("Error al escribir")
        Fin_Si
        c_base:=TRUNC(c_base)
        binario:=Dec_a_Bin(c_base)
        
        Escribir ("Datos envio; numero de envio=",n_envio,",tipo:",tipo_envio,",prioridad:",priori_envio,",codigo binario,",binario)
    Sino
        r:=false
    Fin_Si
    m_total:=m_total+c_base
Fin_Mientras
    Escribir('cant total de envios procesados',n_envio,"monto total:",m_total,"Promedio de costos de los envios estandar", prom_est/cont_est)
FIN_ACCION

----------------------------------------------------------
//ejercicio secuencia parcial
ACCION UTN ES
Ambiente
    sal,sec:secuencia de caracter
    secn: secuencia de enteros
    v:caracter
    i,cont_finales,promo,aprobados,desaprobados,n,n2,vn:entero

    Funcion ConvertiraNumerico(n:caracter):entero ES
        Segun n hacer
            ="0"; ConvertiraNumerico:=0
            ="0"; ConvertiraNumerico:=1
            ="0"; ConvertiraNumerico:=2
            ="0"; ConvertiraNumerico:=3
            ="0"; ConvertiraNumerico:=4
            ="0"; ConvertiraNumerico:=5
            ="0"; ConvertiraNumerico:=6
            ="0"; ConvertiraNumerico:=7
            ="0"; ConvertiraNumerico:=8
            ="0"; ConvertiraNumerico:=9
    Fin_Funcion
    
    Procedimiento DescomponerNum ES
    Ambiente
        d:entero
        k:caracter
    Proceso
        d:=TRUNC(desaprobados/10)
        k:=ConvertiraCaracter(d)
        Grabar(sal,k)
        desaprobados:= desaprobados MOD 10
        k:=ConvertiraCaracter(desaprobados)
        Grabar(sal,k)
    Fin_Procedimiento

Proceso
Arr(sec)
Arr(secn)
Crear(sal)
cont_finales,prom,n,n1:=0 
Mientras NFDS(sec) and NFDS(secn) hacer
    //Para i:=1 hasta 5 hacer
        //Avz(sec,v)
        //Grabar(sal,v)
    //Fin_Para
    contador,desaprobados:=0
    Mientras v<> # hacer
        Avz(sec,v)
        Si v<> # entonces
            Grabar(sal,v)
        Fin_Si
    Fin_Mientras
    Para i:=1 hasta 3 hacer
        Avz(sec,v)
    Fin_Para
    n2:=ConvertiraNumerico(v)*10
    Avz(sec,v)
    n:=ConvertiraNumerico(v) + n2
    
    //ahora que tenemos la cantidad de finales usamos la otra sec
    Para i:=1 hasta n hacer
        Avz(secn,vn)
        Avz(secn,vn)
        Si vn < 6 entonces
            desaprobados:=desaprobados+1
        Sino
            Si vn >= 8 entonces
                prom:=prom+1
            Fin_Si
        Fin_Si
        cont_finales:=cont_finales+n
    Fin_Para
    DescomponerNum()
Fin_Mientras
cont_finales:=prom/cont_finales
Escribir("total de examentes promocionados (nota mayor o igual a 8) de finales rendidos en 2025:",cont_finales)

Cerrar(sec)
Cerrar(secn)
Cerrar(sal)
FIN_ACCION




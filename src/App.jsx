import { useEffect, useState } from 'react'
import styles from './Main.module.css'

function App() {
  const [data, setdata] = useState([])
  useEffect(() => {
    fetch("http://localhost:8080/students")
    .then( response => response.json())
    .then( result => setdata(result))
    .catch( err =>
      console.log('err with fetch')
    );
  },[]);

  const s= {
     marginTop: "15px",
     color: "red"
  }
  return (
    <>
         <div className={styles.main}>
         {
         data.map((value) =>(
          <div className={styles.all} key={value.studendId}>
              <strong style={s}> Student Data</strong>
              <h4>{value.studentId}</h4>
              <h4>{value.studentName}</h4> 
              <h4>{value.studentCourse}</h4>  
          </div>

         ))
         }

         </div>
    </>
  )
}

export default App
